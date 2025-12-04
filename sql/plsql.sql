CREATE OR REPLACE FUNCTION CALCULAR_VALOR_MOVIMENTACOES(p_cliente_id NUMBER)
RETURN NUMBER IS
    qtd NUMBER;
    valor NUMBER := 0;
BEGIN
    SELECT COUNT(*) INTO qtd
    FROM MOVIMENTACAO m
    JOIN CONTA c ON c.id = m.conta_id
    WHERE c.cliente_id = p_cliente_id;

    IF qtd <= 10 THEN
        valor := qtd * 1;
    ELSIF qtd <= 20 THEN
        valor := qtd * 0.75;
    ELSE
        valor := qtd * 0.50;
    END IF;

    RETURN valor;
END;

