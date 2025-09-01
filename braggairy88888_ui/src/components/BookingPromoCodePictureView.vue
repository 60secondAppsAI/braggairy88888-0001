<template> 


    <div>
        <div class="row card-container">
            <div class="col bookingPromoCode-card" v-for="bookingPromoCode in bookingPromoCodes" :key="bookingPromoCode.bookingPromoCodeId">
                <div class="bookingPromoCode-info">
                
                         <div class="bookingPromoCode-image">
                            <img :src="require('@/assets/a01.png')" alt="BookingPromoCode image" class="bookingPromoCode-img" />
                        </div>

  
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
        bookingPromoCodes: Array,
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

.bookingPromoCode-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.bookingPromoCode-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.bookingPromoCode-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.bookingPromoCode-info {
    margin-top: 0px;
}

.bookingPromoCode-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.bookingPromoCode-details p {
    margin-top: 0px;
    text-align: left;
}

.bookingPromoCode-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.bookingPromoCode-image {
	height: 200px;

}

.bookingPromoCode-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
