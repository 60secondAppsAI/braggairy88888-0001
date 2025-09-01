<template> 


    <div>
        <div class="row card-container">
            <div class="col device-card" v-for="device in devices" :key="device.deviceId">
                <div class="device-info">
                
                         <div class="device-image">
                            <img :src="require('@/assets/a01.png')" alt="Device image" class="device-img" />
                        </div>

        		<div class="device-name"><a :href="'#device/' +  device.deviceId"  target="_blank" class="device-link">{{ device.deviceType }}</a></div>
		  	        		<div class="device-detail">{{ device.registrationDate }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        devices: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.device-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.device-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.device-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.device-info {
    margin-top: 0px;
}

.device-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.device-details p {
    margin-top: 0px;
    text-align: left;
}

.device-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.device-image {
	height: 200px;

}

.device-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
