package com.linshuo.second_hand.entity.enums;

public enum NotificationType {
    //商品相关通知
    PRODUCT_COMMENT,        // 商品评论

    //拼车相关通知
    CARPOOL_APPLICANT,           // 拼车加入,通知发布者
    CARPOOL_CONFIRMATION,       //申请已被确认，通知申请者
    CARPOOL_REJECTION,           // 被拒绝
    CARPOOL_CANCELLATION            //拼车行程被取消，通知申请者                  // 系统通知
}
