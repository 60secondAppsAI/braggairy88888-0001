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
            <device-table
            v-if="devices && devices.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:devices="devices"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-devices="getAllDevices"
             >

            </device-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import DeviceTable from "@/components/DeviceTable";
import DeviceService from "../services/DeviceService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    DeviceTable,
  },
  data() {
    return {
      devices: [],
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
    async getAllDevices(sortBy='deviceId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await DeviceService.getAllDevices(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.devices.length) {
					this.devices = response.data.devices;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching devices:", error);
        }
        
      } catch (error) {
        console.error("Error fetching device details:", error);
      }
    },
  },
  mounted() {
    this.getAllDevices();
  },
  created() {
    this.$root.$on('searchQueryForDevicesChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllDevices();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllDevices('deviceId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
