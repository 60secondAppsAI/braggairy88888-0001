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
            <promoCode-table
            v-if="promoCodes && promoCodes.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:promoCodes="promoCodes"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-promo-codes="getAllPromoCodes"
             >

            </promoCode-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import PromoCodeTable from "@/components/PromoCodeTable";
import PromoCodeService from "../services/PromoCodeService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    PromoCodeTable,
  },
  data() {
    return {
      promoCodes: [],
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
    async getAllPromoCodes(sortBy='promoCodeId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await PromoCodeService.getAllPromoCodes(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.promoCodes.length) {
					this.promoCodes = response.data.promoCodes;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching promoCodes:", error);
        }
        
      } catch (error) {
        console.error("Error fetching promoCode details:", error);
      }
    },
  },
  mounted() {
    this.getAllPromoCodes();
  },
  created() {
    this.$root.$on('searchQueryForPromoCodesChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllPromoCodes();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllPromoCodes('promoCodeId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
