# Define os diretórios
SRC_DIR = src
BIN_DIR = bin

# Define o compilador e o caminho para os arquivos .java
JAVAC = javac
JAVA = java
SRC_FILES = $(wildcard $(SRC_DIR)/modelo/*.java $(SRC_DIR)/controle/*.java $(SRC_DIR)/visao/*.java)

# Cria o diretório bin, caso não exista
$(BIN_DIR):
	mkdir -p $(BIN_DIR)

# Regra all: compila todas as classes
all: $(BIN_DIR) $(SRC_FILES)
	$(JAVAC) -d $(BIN_DIR) $(SRC_FILES)

# Regra run: executa o programa após a compilação
run: all
	$(JAVA) -cp $(BIN_DIR) controle.Jogo

# Regra dev: compila e executa o programa em sequência
dev: all run

# Limpa a pasta bin
clean:
	rm -rf $(BIN_DIR)/*

