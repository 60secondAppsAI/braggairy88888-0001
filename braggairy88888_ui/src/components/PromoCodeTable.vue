
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Promo Codes</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalPromoCodes = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalPromoCodes">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add PromoCode</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="PromoCodeId" type="text" placeholder="Enter PromoCodeId" v-model="promoCodeToAdd.promoCodeId"></base-input>
  <base-input label="Code" type="text" placeholder="Enter Code" v-model="promoCodeToAdd.code"></base-input>
  <base-input label="DiscountPercentage" type="text" placeholder="Enter DiscountPercentage" v-model="promoCodeToAdd.discountPercentage"></base-input>
  <base-input label="ExpiryDate" type="text" placeholder="Enter ExpiryDate" v-model="promoCodeToAdd.expiryDate"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">PromoCodes</span>
          <span>({{this.totalElements}})</span>
          <span><a-pagination
				      :current="pagination.current"
				      :total="pagination.total"
				      :pageSize="pagination.pageSize"
				      @change="onTableChange"
				      show-size-changer
				      :pageSizeOptions="['5','10', '20', '30', '40']"
				      @showSizeChange="handleSizeChange"
				    /></span>
</div>
			<div class="toggle-view">
				<base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
			</div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columnsBound" :data-source="promoCodes" :row-key="record => record.PromoCodeId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="promoCodeId" slot-scope="dataIndex">
	              	<router-link  :to="`/promoCode/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
	              </template>



             <template slot="lastModified" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
              	{{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <PromoCodePictureView :promoCodes="promoCodes" />
          </div>

        </card>
      </div>
    </div>

  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import PromoCodeService from "../services/PromoCodeService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import PromoCodePictureView from './PromoCodePictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const promoCodesColumns = [
  "promoCodeId",
  "promoCodeId"
]

export default {
  props: {
    promoCodes: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,

    Pagination,
    PromoCodePictureView
  },

  data() {
    return {
      modalPromoCodes: false,
        isTableView: false,

      columns: [
        {
          title: 'Promo Code Id',
		dataIndex: 'promoCodeId',
          visible: true,
          scopedSlots: { customRender: 'promoCodeId' },
          sorter: true
          //sorter: (a, b) => a.promoCodeId - b.promoCodeId,
          //sorter: (a, b) => a.promoCodeId.localeCompare(b.promoCodeId),
        },
        {
          title: 'Code',
		dataIndex: 'code',
          visible: true,
          scopedSlots: { customRender: 'code' },
          sorter: true
          //sorter: (a, b) => a.code - b.code,
          //sorter: (a, b) => a.code.localeCompare(b.code),
        },
        {
          title: 'Discount Percentage',
		dataIndex: 'discountPercentage',
          visible: true,
          scopedSlots: { customRender: 'discountPercentage' },
          sorter: true
          //sorter: (a, b) => a.discountPercentage - b.discountPercentage,
          //sorter: (a, b) => a.discountPercentage.localeCompare(b.discountPercentage),
        },
        {
          title: 'Expiry Date',
		dataIndex: 'expiryDate',
          visible: true,
          scopedSlots: { customRender: 'expiryDate' },
          sorter: true
          //sorter: (a, b) => a.expiryDate - b.expiryDate,
          //sorter: (a, b) => a.expiryDate.localeCompare(b.expiryDate),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} promoCodes`,
			},

			promoCodes: [],
			promoCodeToAdd: {},

			promoCodesTable: {
				columns: [...promoCodesColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'promoCodeId',           // Column to sort by
			sortOrder: 'desc',     // Sort order (asc or desc)
			searchQuery: '',      // Search query
			searchLoading: false, // Initialize searchLoading property

			requestPageSize: null,
			requestPage: null,
		};
	},

	watch: {
		searchQuery: {
			handler: "handleSearchQueryChanged", // Call the fetchData method when searchQuery changes
			immediate: true, // Trigger immediately when the component is mounted
		},
		page(newPage) {
			this.pagination.current = newPage;
		},
		totalElements(newTotal) {
			this.pagination.total = newTotal;
		},
		pageSize(newSize) {
			this.pagination.pageSize = newSize;
		},
	},

	methods: {

		formatDate,
		formatTime,
	    formatCurrency,
		onTableChange,
		handleSizeChange,
		toggleView,
		initializeColumns,
  
		handleSearchQueryChanged() {
			console.log("handleSearchQueryChanged CALLED FROM @search")
			this.$root.$emit('searchQueryForPromoCodesChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderPromoCodesTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let promoCodesTableData = [];
			for (let i = 0; i < this.promoCodes.length; i++) {
				promoCodesTableData.push({
					id: i,
					promoCodeId: this.promoCodes[i].promoCodeId,
					promoCodeId: this.promoCodes[i].promoCodeId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-promo-codes', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
		},

	    routingToPropertyDetail(id) {
	      this.$router.push({ name: 'PropertyDetail', params: { propertyId: id.toString() }})
	    },
	    routingToUserDetail(id) {
	      this.$router.push({ name: 'UserDetail', params: { userId: id.toString() }})
	    },
	    routingToListingDetail(id) {
	      this.$router.push({ name: 'ListingDetail', params: { listingId: id.toString() }})
	    },
	    routingToBookingDetail(id) {
	      this.$router.push({ name: 'BookingDetail', params: { bookingId: id.toString() }})
	    },
	    routingToReviewDetail(id) {
	      this.$router.push({ name: 'ReviewDetail', params: { reviewId: id.toString() }})
	    },
	    routingToAmenityDetail(id) {
	      this.$router.push({ name: 'AmenityDetail', params: { amenityId: id.toString() }})
	    },
	    routingToPropertyAmenityDetail(id) {
	      this.$router.push({ name: 'PropertyAmenityDetail', params: { propertyAmenityId: id.toString() }})
	    },
	    routingToMessageDetail(id) {
	      this.$router.push({ name: 'MessageDetail', params: { messageId: id.toString() }})
	    },
	    routingToPaymentDetail(id) {
	      this.$router.push({ name: 'PaymentDetail', params: { paymentId: id.toString() }})
	    },
	    routingToHostResponseDetail(id) {
	      this.$router.push({ name: 'HostResponseDetail', params: { hostResponseId: id.toString() }})
	    },
	    routingToHostDetail(id) {
	      this.$router.push({ name: 'HostDetail', params: { hostId: id.toString() }})
	    },
	    routingToGuestDetail(id) {
	      this.$router.push({ name: 'GuestDetail', params: { guestId: id.toString() }})
	    },
	    routingToPromoCodeDetail(id) {
	      this.$router.push({ name: 'PromoCodeDetail', params: { promoCodeId: id.toString() }})
	    },
	    routingToBookingPromoCodeDetail(id) {
	      this.$router.push({ name: 'BookingPromoCodeDetail', params: { bookingPromoCodeId: id.toString() }})
	    },
	    routingToHostVerificationDetail(id) {
	      this.$router.push({ name: 'HostVerificationDetail', params: { hostVerificationId: id.toString() }})
	    },
	    routingToCancellationPolicyDetail(id) {
	      this.$router.push({ name: 'CancellationPolicyDetail', params: { cancellationPolicyId: id.toString() }})
	    },
	    routingToInvoiceDetail(id) {
	      this.$router.push({ name: 'InvoiceDetail', params: { invoiceId: id.toString() }})
	    },
	    routingToDeviceDetail(id) {
	      this.$router.push({ name: 'DeviceDetail', params: { deviceId: id.toString() }})
	    },
	    routingToNotificationDetail(id) {
	      this.$router.push({ name: 'NotificationDetail', params: { notificationId: id.toString() }})
	    },
	    routingToWishlistDetail(id) {
	      this.$router.push({ name: 'WishlistDetail', params: { wishlistId: id.toString() }})
	    },
    
		async handleAddSubmitted() {
	      this.modalPromoCodes = false;
	
	      const currentDate = new Date().getTime();
	      this.promoCodeToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.promoCodeToAdd);
	      console.log(jsonData);
	      
	      const res = await PromoCodeService.addPromoCode(jsonData);
	
	      if (res.status === 200) {
	        this.$notify({
	          component: NotificationTemplate,
	          icon: "tim-icons icon-bell-55",
	          type: "success",
	          timeout: 3000,
	        });
	      }
		},
	},
	computed: {
	    columnsBound() {
	      return buildColumnsBound(this.columns, this.sortBy, this.sortOrder);
	    }
	},
	mounted() {
	  	this.initializeColumns();
	    this.renderPromoCodesTable();
	}
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
	text-align: center;
}
.ant-table-thead th span {
	text-align: center;
	width: 100%
}
.ant-table-fixed td span {
    text-align: center;
}

.table-title {
	font-size: 1.75rem;
	font-weight: bold;
	font-style: italic;
	color: rgb(52, 152, 219); 
	text-align: left;
	padding: 0px 15px;
}

.promoCode-link {
	color: #11ba81;
}

</style>
