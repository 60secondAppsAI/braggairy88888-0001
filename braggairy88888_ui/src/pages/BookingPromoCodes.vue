<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card class="card-plain">
          <!-- <template slot="header">
            <h4 class="card-title">Table on Plain Background</h4>
            <p class="category">Here is a subtitle for this table</p>
          </template>-->
          <div class="table-full-width text-left">
            <bookingPromoCode-table
            v-if="bookingPromoCodes && bookingPromoCodes.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:bookingPromoCodes="bookingPromoCodes"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-booking-promo-codes="getAllBookingPromoCodes"
             >

            </bookingPromoCode-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import BookingPromoCodeTable from "@/components/BookingPromoCodeTable";
import BookingPromoCodeService from "../services/BookingPromoCodeService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    BookingPromoCodeTable,
  },
  data() {
    return {
      bookingPromoCodes: [],
	  totalElements: 0,
      page: 0,
      searchQuery: '',     
      table1: {
        title: "Simple Table",
        columns: [...tableColumns],
        data: [...tableData],
      },
    };
  },
  methods: {
    async getAllBookingPromoCodes(sortBy='bookingPromoCodeId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await BookingPromoCodeService.getAllBookingPromoCodes(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.bookingPromoCodes.length) {
					this.bookingPromoCodes = response.data.bookingPromoCodes;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching bookingPromoCodes:", error);
        }
        
      } catch (error) {
        console.error("Error fetching bookingPromoCode details:", error);
      }
    },
  },
  mounted() {
    this.getAllBookingPromoCodes();
  },
  created() {
    this.$root.$on('searchQueryForBookingPromoCodesChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllBookingPromoCodes();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllBookingPromoCodes('bookingPromoCodeId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
