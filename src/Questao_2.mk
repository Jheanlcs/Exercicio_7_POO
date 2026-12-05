O try-with-resources permite que os recursos utilizados dentro do bloco try sejam fechados
automaticamente, mesmo quando ocorre uma exceção. Ele deve ser utilizado principalmente ao
trabalhar com arquivos e conexões com bancos de dados.
As interfaces compatíveis são AutoCloseable e Closeable.