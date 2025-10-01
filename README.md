Avaliação Prática - Padrões de Projeto (Java)


Este projeto contém as soluções para as 5 questões propostas na avaliação.


### Questões e Padrões aplicados
- **Questão 1**: Strategy (cálculo de tarifas de transporte).
- **Questão 2**: Factory Method / Simple Factory (processadores de pagamento).
- **Questão 3**: Observer (notificações de notícias por tópicos).
- **Questão 4**: Decorator (relatórios com funcionalidades opcionais).
- **Questão 5**: Prototype (modelos de documentos personalizáveis).


### Como compilar e executar


No diretório raiz:
```bash
javac -d out $(find src -name "*.java")
```


Para executar uma questão específica:
```bash
java -cp out q1_strategy_transport.Q1Main
java -cp out q2_factory_payment.Q2Main
java -cp out q3_observer_news.Q3Main
java -cp out q4_decorator_report.Q4Main
java -cp out q5_prototype_templates.Q5Main
```