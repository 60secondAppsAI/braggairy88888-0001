<template> 


    <div>
        <div class="row card-container">
            <div class="col promoCode-card" v-for="promoCode in promoCodes" :key="promoCode.promoCodeId">
                <div class="promoCode-info">
                
                         <div class="promoCode-image">
                            <img :src="require('@/assets/a01.png')" alt="PromoCode image" class="promoCode-img" />
                        </div>

        		<div class="promoCode-name"><a :href="'#promoCode/' +  promoCode.promoCodeId"  target="_blank" class="promoCode-link">{{ promoCode.code }}</a></div>
		  	        		<div class="promoCode-detail">{{ promoCode.discountPercentage }}</div>
	        		<div class="promoCode-detail">{{ promoCode.expiryDate }}</div>
	  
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
        promoCodes: Array,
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

.promoCode-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.promoCode-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.promoCode-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.promoCode-info {
    margin-top: 0px;
}

.promoCode-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.promoCode-details p {
    margin-top: 0px;
    text-align: left;
}

.promoCode-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.promoCode-image {
	height: 200px;

}

.promoCode-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
