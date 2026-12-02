package com.campus.service;

import com.campus.bean.Review;
import com.campus.bean.User;
import com.campus.dao.ReviewDao;
import com.campus.dao.UserDao;

import java.math.BigDecimal;
import java.util.List;

public class ReviewService {

    private final ReviewDao reviewDao = new ReviewDao();
    private final UserDao userDao = new UserDao();

    public boolean submit(Review review) {
        Review existing = reviewDao.findByTaskId(review.getTaskId());
        if (existing != null) {
            throw new IllegalStateException("该任务已评价");
        }
        reviewDao.insert(review);

        List<Review> all = reviewDao.findByReviewee(review.getRevieweeId());
        long count = all.size();
        BigDecimal total = BigDecimal.ZERO;
        for (Review r : all) total = total.add(new BigDecimal(r.getScore()));
        BigDecimal avg = total.divide(new BigDecimal(count), 2, BigDecimal.ROUND_HALF_UP);
        userDao.updateRating(review.getRevieweeId(), avg);

        return true;
    }
}

