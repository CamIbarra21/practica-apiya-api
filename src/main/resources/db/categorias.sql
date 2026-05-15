CREATE OR REPLACE FUNCTION fn_get_by_categories(customer_id BIGINT)
RETURNS TABLE(categoria VARCHAR, total_billings BIGINT, total_amount NUMERIC) AS $$
BEGIN
RETURN QUERY
SELECT sp.category::VARCHAR, COUNT(*)::BIGINT, COALESCE(SUM(b.amount), 0)::NUMERIC
FROM billings b
         INNER JOIN serviceProviders sp ON b.service_provider_id = sp.id
WHERE b.customer_id = customer_id
GROUP BY sp.category
ORDER BY total_amount DESC;
END;
$$ LANGUAGE plpgsql;