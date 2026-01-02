package com.example.sellermanager.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.sellermanager.entity.OrderEntity;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {

    // Chart A
	@Query(value = """
		    SELECT date_trunc('hour', created_at) AS hour,
		           COUNT(*) AS total_orders
		    FROM orders
		    WHERE created_at BETWEEN :start AND :end
		    GROUP BY hour
		    ORDER BY hour
		""", nativeQuery = true)
		List<Object[]> hourlyOrders(
		    @Param("start") LocalDateTime start,
		    @Param("end") LocalDateTime end
		);


    // Chart B
		@Query(value = """
			    SELECT DATE(created_at) AS day,
			           COUNT(DISTINCT user_id) AS new_customers
			    FROM orders o
			    WHERE created_at = (
			        SELECT MIN(created_at)
			        FROM orders
			        WHERE user_id = o.user_id
			    )
			    AND created_at >= CURRENT_DATE - INTERVAL '7 days'
			    GROUP BY day
			    ORDER BY day
			""", nativeQuery = true)
			List<Object[]> newCustomersLast7Days();

    // Chart C
			@Query(value = """
				    SELECT date_trunc('month', created_at) AS month,
				           SUM(total) AS total_sales
				    FROM orders
				    GROUP BY month
				    ORDER BY month DESC
				    LIMIT 12
				""", nativeQuery = true)
				List<Object[]> monthlySales();


}

