enum class StatusOS {
    AGUARDANDO_APROVACAO, // Orçamento enviado ao cliente
    AGUARDANDO_PECA,      // Peça necessária pedida
    EM_FUNILARIA,         // Serviço de lataria em andamento
    EM_PREPARACAO,        // Preparação para pintura (massa, lixamento)
    EM_PINTURA,           // Na cabine de pintura
    EM_MONTAGEM,          // Montagem e polimento
    FINALIZADO,           // Pronto para entrega
    CANCELADO             // Serviço cancelado
}

/**
 * Representa o dono do veículo.
 * @property id ID único (gerado pelo Firebase Auth ou Firestore)
 * @property nome Nome completo
 * @property telefone Telefone para contato (WhatsApp)
 * @property email (Opcional)
 */
data class Cliente(
    val id: String = "",
    val nome: String = "",
    val telefone: String = ""
)

/**
 * Representa o veículo a ser reparado.
 * @property id (Pode ser a própria placa para facilitar a busca)
 * @property clienteId A quem o veículo pertence (Chave estrangeira para a coleção 'clientes')
 * @property placa Placa do veículo (ex: "ABC1D23")
 * @property modelo Modelo (ex: "Onix")
 * @property marca (ex: "Chevrolet")
 * @property ano Int
 * @property cor (ex: "Prata")
 */
data class Veiculo(
    val id: String = "", // Usar a placa como ID
    val clienteId: String = "",
    val placa: String = "",
    val modelo: String = "",
    val marca: String = "",
    val ano: Int = 0,
    val cor: String = ""
)

/**
 * A entidade central do app: Ordem de Serviço.
 * @property id ID único da OS (gerado pelo Firestore)
 * @property numeroOS Um número legível para o cliente (ex: 2025-001)
 * @property clienteId
 * @property veiculoId (Placa)
 * @property dataEntrada Timestamp de quando o carro chegou
 * @property dataPrevistaSaida Timestamp da promessa de entrega
 * @property status O status atual do serviço (usando o Enum)
 * @property servicosDescricao Descrição textual dos serviços a serem feitos.
 * @property observacoes (Opcional) Quaisquer notas adicionais.
 */
data class OrdemDeServico(
    val id: String = "",
    val numeroOS: String = "",
    val clienteId: String = "",
    val veiculoId: String = "",
    val dataEntrada: Long = System.currentTimeMillis(),
    val dataPrevistaSaida: Long = 0L,
    val status: StatusOS = StatusOS.AGUARDANDO_APROVACAO,
    val servicosDescricao: String = "",
    val observacoes: String = ""
)

/**
 * (Opcional - Módulo de Estoque)
 * Representa um item de consumo no estoque.
 * @property id
 * @property nomeItem (ex: "Lata Verniz 8000")
 * @property qtdEmEstoque Quantidade atual
 * @property qtdMinima Ponto de pedido (para alertar o gestor)
 */
data class MaterialEstoque(
    val id: String = "",
    val nomeItem: String = "",
    val qtdEmEstoque: Int = 0,
    val qtdMinima: Int = 5
)