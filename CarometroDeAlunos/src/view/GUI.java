package view;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import model.Aluno;
import model.Curso;
import model.Escola;
import model.Pessoa;
import model.RegistroProfessor;
import model.RegistroProfessorDescricao;
import model.Turma;
import model.Usuario;
import model.VidaAcademica;

public class GUI {

    Scanner sc = new Scanner(System.in);
    DateTimeFormatter df = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public int menuBoasVindas() {
        System.out.println("\nBEM VINDO AO CAROMETRO DE ALUNOS");
        System.out.println("1. LOGIN");
        System.out.println("2. SAIR");
        System.out.print("DIGITE SUA OPÇÃO: ");
        int opc = Integer.parseInt(sc.nextLine());
        return opc;
    }

    public Usuario pegarLogin() {
        System.out.print("\nLOGIN: ");
        String login = sc.nextLine();
        System.out.print("SENHA: ");
        String senha = sc.nextLine();

        Usuario u = new Usuario();
        u.setLogin(login);
        u.setSenha(senha);
        return u;
    }

    public int menuAdmGeral() {
        System.out.println("\nMENU ADMINISTRADOR GERAL");
        System.out.println("1. MENU ESCOLAS");
        System.out.println("2. MENU USUÁRIOS");
        System.out.println("3. VOLTAR");
        System.out.println("4. SAIR");
        System.out.print("DIGITE SUA OPÇÃO: ");
        int opc = Integer.parseInt(sc.nextLine());
        return opc;
    }

    public int crudEscola() {
        System.out.println("\nMENU DE ESCOLAS");
        System.out.println("1. CADASTRAR ESCOLA");
        System.out.println("2. MOSTRAR ESCOLAS");
        System.out.println("3. ALTERAR ESCOLA");
        System.out.println("4. EXCLUIR ESCOLA");
        System.out.println("5. VOLTAR");
        System.out.println("6. SAIR");
        System.out.print("DIGITE SUA OPÇÃO: ");
        int opc = Integer.parseInt(sc.nextLine());
        return opc;
    }

    public Escola criarEscola() {
        System.out.print("\nDIGITE O NOME DA ESCOLA: ");
        String nome = sc.nextLine();
        System.out.print("DIGITE A CIDADE DA ESCOLA: ");
        String cidade = sc.nextLine();
        System.out.print("DIGITE O TELEFONE DA ESCOLA: ");
        String telefone = sc.nextLine();
        Escola e = new Escola(nome, cidade, telefone, LocalDateTime.now());
        return e;
    }

    public long escolherEscola() {
        System.out.print("\nDIGITE O ID DA ESCOLA ESCOLHIDA: ");
        long opc = Long.parseLong(sc.nextLine());
        return opc;
    }

    public int escolherAtributoEscola() {
        System.out.println("\nESCOLHA O ATRIBUTO QUE QUER ALTERAR");
        System.out.println("1. NOME");
        System.out.println("2. CIDADE");
        System.out.println("3. TELEFONE");
        System.out.print("DIGITE SUA OPÇÃO: ");
        int opc = Integer.parseInt(sc.nextLine());
        return opc;
    }

    public String pegarNovoValorAtributo() {
        System.out.print("\nDIGITE O NOVO VALOR PARA O ATRIBUTO ESCOLHIDO: ");
        String alt = sc.nextLine();
        return alt;
    }

    public int crudUsuario() {
        System.out.println("\nMENU DE USUÁRIOS");
        System.out.println("1. CADASTRAR USUÁRIO");
        System.out.println("2. MOSTRAR USUÁRIOS");
        System.out.println("3. ALTERAR USUÁRIO");
        System.out.println("4. EXCLUIR USUÁRIO");
        System.out.println("5. VOLTAR");
        System.out.println("6. SAIR");
        System.out.print("DIGITE SUA OPÇÃO: ");
        int opc = Integer.parseInt(sc.nextLine());
        return opc;
    }

    public long escolherPessoa() {
        System.out.println("\nINFORME O ID DA PESSOA PARA CRIAR UM USUÁRIO OU");
        System.out.println("DIGITE 0 (ZERO) PARA CRIAR UMA NOVA PESSOA");
        System.out.print("DIGITE SUA OPÇÃO: ");
        long opc = Long.parseLong(sc.nextLine());
        return opc;
    }

    public Pessoa criarPessoa() {
        System.out.print("\nDIGITE O NOME DA PESSOA: ");
        String nome = sc.nextLine();
        System.out.print("DIGITE A DATA DE NASCIMENTO DA PESSOA (dd/mm/yyyy): ");
        LocalDate nascimento = LocalDate.parse(sc.nextLine(), df);
        System.out.print("DIGITE O TELEFONE DA PESSOA: ");
        String telefone = sc.nextLine();
        Pessoa p = new Pessoa(nome, nascimento, telefone, LocalDateTime.now());
        return p;
    }

    public int escolherTipoUsuario() {
        System.out.println("\nESCOLHA O TIPO DE USUÁRIO");
        System.out.println("1. ADMINISTRADOR DE ESCOLA");
        System.out.println("2. FUNCIONARIO DE ESCOLA");
        System.out.print("DIGITE SUA OPÇÃO: ");
        int opc = Integer.parseInt(sc.nextLine());
        return opc;
    }

    public Usuario criarUsuario(Pessoa p, Escola e, String t) {
        System.out.print("\nDIGITE O LOGIN DO USUÁRIO: ");
        String login = sc.nextLine();
        System.out.print("DIGITE A SENHA DO USUÁRIO: ");
        String senha = sc.nextLine();
        Usuario u = new Usuario(p, e, login, senha, t, LocalDateTime.now());
        return u;
    }

    public long escolherUsuario() {
        System.out.print("\nDIGITE O ID DO USUÁRIO ESCOLHIDO: ");
        long opc = Long.parseLong(sc.nextLine());
        return opc;
    }

    public int escolherAtributoUsuario() {
        System.out.println("\nESCOLHA O ATRIBUTO QUE QUER ALTERAR");
        System.out.println("1. LOGIN");
        System.out.println("2. SENHA");
        System.out.print("DIGITE SUA OPÇÃO: ");
        int opc = Integer.parseInt(sc.nextLine());
        return opc;
    }

    public int menuAdmEscola() {
        System.out.println("\nMENU ADMINISTRADOR DE ESCOLAS");
        System.out.println("1. CRUD ESCOLAS");
        System.out.println("2. CRUD CURSOS");
        System.out.println("3. CRUD TURMAS");
        System.out.println("4. CRUD ALUNOS");
        System.out.println("5. CRUD MATRICULAS");
        System.out.println("6. VINCULAR FUNCIONARIO A ESCOLA");
        System.out.println("7. VOLTAR");
        System.out.println("8. SAIR");
        System.out.print("DIGITE SUA OPÇÃO: ");
        int opc = Integer.parseInt(sc.nextLine());
        return opc;
    }

    public int crudCurso() {
        System.out.println("\nMENU DE CURSOS");
        System.out.println("1. CADASTRAR CURSO");
        System.out.println("2. MOSTRAR CURSOS");
        System.out.println("3. ALTERAR CURSO");
        System.out.println("4. EXCLUIR CURSO");
        System.out.println("5. VOLTAR");
        System.out.println("6. SAIR");
        System.out.print("DIGITE SUA OPÇÃO: ");
        int opc = Integer.parseInt(sc.nextLine());
        return opc;
    }

    public int escolherTipoCurso() {
        System.out.println("\nESCOLHA O TIPO DO CURSO: ");
        System.out.println("1. SUPERIOR");
        System.out.println("2. INTEGRADO");
        System.out.println("3. CONCOMITANTE");
        System.out.print("DIGITE SUA OPÇÃO: ");
        int opc = Integer.parseInt(sc.nextLine());
        return opc;
    }

    public Curso criarCurso(String tipo) {
        System.out.print("\nDIGITE O NOME DO CURSO: ");
        String nome = sc.nextLine();
        System.out.print("DIGITE A SIGLA DO CURSO: ");
        String sigla = sc.nextLine();
        Curso c = new Curso(nome, sigla, tipo, LocalDateTime.now());
        return c;
    }

    public long escolherCurso() {
        System.out.print("DIGITE O ID DO CURSO ESCOLHIDO: ");
        long opc = Long.parseLong(sc.nextLine());
        return opc;
    }

    public int escolherAtributoCurso() {
        System.out.println("ESCOLHA O ATRIBUTO QUE QUER ALTERAR");
        System.out.println("1. NOME");
        System.out.println("2. SIGLA");
        System.out.println("3. TIPO");
        System.out.print("DIGITE SUA OPÇÃO: ");
        int opc = Integer.parseInt(sc.nextLine());
        return opc;
    }

    public int crudTurma() {
        System.out.println("\nMENU DE TURMAS");
        System.out.println("1. CADASTRAR TURMA");
        System.out.println("2. MOSTRAR TURMAS");
        System.out.println("3. ALTERAR TURMA");
        System.out.println("4. EXCLUIR TURMA");
        System.out.println("5. VOLTAR");
        System.out.println("6. SAIR");
        System.out.print("DIGITE SUA OPÇÃO: ");
        int opc = Integer.parseInt(sc.nextLine());
        return opc;
    }

    public Turma criarTurma(Curso c, Escola e) {
        String nome;
        String periodo;

        if (c.getTipo().equals("SUPERIOR")) {
            System.out.println("\nINFORME O NOME DA TURMA COM BASE NOS EXEMPLOS A SEGUIR: ");
            System.out.println("EXEMPLO: 1° ADS, 1° EC, 2° ADS, 2º EC");
            System.out.print("DIGITE O NOME DA TURMA: ");
            nome = sc.nextLine();

            System.out.println("\nINFORME O PERIODO DA TURMA COM BASE NOS EXEMPLOS A SEGUIR:");
            System.out.println("SUPERIOR (ANO-SEMESTRE) EXEMPLO: 2025-1, 2025-2");
            System.out.print("DIGITE O PERIODO DA TURMA: ");
            periodo = sc.nextLine();
        } else {
            System.out.println("\nINFORME O NOME DA TURMA COM BASE NOS EXEMPLOS A SEGUIR: ");
            System.out.println("INTEGRAL OU CONCOMITANTE. EXEMPLO: TCG1, TCG2, TCG3");
            System.out.print("DIGITE O NOME DA TURMA: ");
            nome = sc.nextLine();

            System.out.println("\nINFORME O PERIODO DA TURMA COM BASE NOS EXEMPLOS A SEGUIR:");
            System.out.println("INTEGRAL OU CONCOMITANTE (ANO). EXEMPLO: 2025");
            System.out.print("DIGITE O PERIODO DA TURMA: ");
            periodo = sc.nextLine();
        }
        String status = "INATIVO";
        Turma t = new Turma(nome, c, e, periodo, status, LocalDateTime.now());

        return t;
    }

    public long escolherTurma() {
        System.out.print("DIGITE O ID DA TURMA ESCOLHIDA: ");
        long opc = Long.parseLong(sc.nextLine());
        return opc;
    }

    public int escolherAtributoTurma() {
        System.out.println("ESCOLHA O ATRIBUTO QUE QUER ALTERAR");
        System.out.println("1. NOME");
        System.out.println("2. PERIODO");
        System.out.println("3. STATUS");
        System.out.print("DIGITE SUA OPÇÃO: ");
        int opc = Integer.parseInt(sc.nextLine());
        return opc;
    }

    public int pegarNovoValorStatus() {
        System.out.println("\nESCOLHA O NOVO VALOR PARA O ATRIBUTO QUE QUER ALTERAR");
        System.out.println("1. ATIVO");
        System.out.println("2. INATIVO");
        System.out.print("DIGITE SUA OPCAO: ");
        int opc = Integer.parseInt(sc.nextLine());
        return opc;
    }

    public int crudAluno() {
        System.out.println("\nMENU DE ALUNOS");
        System.out.println("1. CADASTRAR ALUNO");
        System.out.println("2. MOSTRAR ALUNOS");
        System.out.println("3. ALTERAR ALUNO");
        System.out.println("4. EXCLUIR ALUNO");
        System.out.println("5. VOLTAR");
        System.out.println("6. SAIR");
        System.out.print("DIGITE SUA OPCAO: ");
        int opc = Integer.parseInt(sc.nextLine());
        return opc;
    }

    public int modoCriarAluno() {
        System.out.println("\nESCOLHA A FORMA DE CRIAÇÃO DO ALUNO");
        System.out.println("1. CRIAR MANUALMENTE");
        System.out.println("2. IMPORTAR DE UM ARQUIVO");
        System.out.print("DIGITE SUA OPÇÃO: ");
        int opc = Integer.parseInt(sc.nextLine());
        return opc;
    }

    public boolean importacaoAluno() {
        System.out.println("\nCOLOQUE AS INFORMAÇÕES DO ALUNO NO ARQUIVO aluno.txt NA PASTA ImportacaoAluno");
        System.out.println("COLOQUE AS INFORMAÇÕES DA SEGUINTE MANEIRA:");
        System.out.println("\nNOME | CPF | NASCIMENTO(DD/MM/YYY) | TELEFONE | EMAIL");
        System.out.println("\nESCOLHA UMA OPÇÃO APÓS TERMINAR DE INSERIR AS INFORMAÇÕES DO ALUNO NO ARQUIVO aluno.txt");
        System.out.println("1. CONTINUAR IMPORTAÇÃO");
        System.out.println("2. CANCELAR IMPORTAÇÃO");
        System.out.print("DIGITE SUA OPÇÃO: ");
        int opc = Integer.parseInt(sc.nextLine());

        if (opc == 1) {
            return true;
        } else {
            return false;
        }
    }

    public Aluno criarAluno() {
        System.out.print("\nDIGITE O NOME DO ALUNO: ");
        String nome = sc.nextLine();
        System.out.print("DIGITE O CPF DO ALUNO (XXX.XXX.XXX-XX): ");
        String cpf = sc.nextLine();
        System.out.print("DIGITE A DATA DE NASCIMENTO DO ALUNO (DD/MM/YYYY): ");
        LocalDate nascimento = LocalDate.parse(sc.nextLine(), df);
        System.out.print("DIGITE O TELEFONE DO ALUNO: ");
        String telefone = sc.nextLine();
        System.out.print("DIGITE O EMAIL DO ALUNO: ");
        String email = sc.nextLine();
        Aluno a = new Aluno(nome, cpf, nascimento, telefone, email, LocalDateTime.now());
        return a;
    }

    public long escolherAluno() {
        System.out.print("DIGITE O ID DO ALUNO ESCOLHIDO: ");
        long opc = Long.parseLong(sc.nextLine());
        return opc;
    }

    public int escolherAtributoAluno() {
        System.out.println("ESCOLHA O ATRIBUTO QUE QUER ALTERAR");
        System.out.println("1. NOME");
        System.out.println("2. TELEFONE");
        System.out.println("3. EMAIL");
        System.out.print("DIGITE SUA OPÇÃO: ");
        int opc = Integer.parseInt(sc.nextLine());
        return opc;
    }

    public int crudMatricula() {
        System.out.println("\nMENU DE MATRÍCULAS");
        System.out.println("1. CADASTRAR MATRÍCULA");
        System.out.println("2. MOSTRAR MATRÍCULAS");
        System.out.println("3. ALTERAR MATRÍCULAS");
        System.out.println("4. EXCLUIR MATRÍCULAS");
        System.out.println("5. VOLTAR");
        System.out.println("6. SAIR");
        System.out.print("DIGITE SUA OPCAO: ");
        int opc = Integer.parseInt(sc.nextLine());
        return opc;
    }

    public long escolherMatricula() {
        System.out.print("DIGITE O ID DA MATRÍCULA ESCOLHIDA: ");
        long opc = Long.parseLong(sc.nextLine());
        return opc;
    }

    public int escolherModoAlterar() {
        System.out.println("\nESCOLHA A FORMA DE ALTERAR A MATRÍCULA");
        System.out.println("1. ALUNO POR ALUNO");
        System.out.println("2. TURMA INTEIRA");
        System.out.print("DIGITE SUA OPÇÃO: ");
        int opc = Integer.parseInt(sc.nextLine());
        return opc;
    }

    public long escolherTurmaDestino() {
        System.out.print("DIGITE O ID DA TURMA ESCOLHIDA COMO DESTINO: ");
        long opc = Long.parseLong(sc.nextLine());
        return opc;
    }

    public boolean querMudarPeriodo(Turma tDestino) {
        System.out.println("\nNOVA TURMA DO ALUNO: \n" + tDestino);
        System.out.println("\nDESEJA ALTERAR O PERIODO DESSA TURMA");
        System.out.println("1. SIM");
        System.out.println("2. NAO");
        System.out.print("DIGITE SUA OPCAO: ");
        int opc = Integer.parseInt(sc.nextLine());

        if (opc == 1) {
            return true;
        } else {
            return false;
        }
    }

    public int vincularFuncionarioEscola() {
        System.out.println("\n1. VINCULAR USUARIO");
        System.out.println("2. REMOVER USUARIO");
        System.out.println("3. MOSTRAR USUARIO");
        System.out.println("4. VOLTAR");
        System.out.println("5. SAIR");
        System.out.print("DIGITE SUA OPCAO: ");
        int opc = Integer.parseInt(sc.nextLine());
        return opc;
    }

    public long escolherEscolaDestino() {
        System.out.print("DIGITE O ID DA ESCOLA ESCOLHIDA COMO DESTINO: ");
        long opc = Long.parseLong(sc.nextLine());
        return opc;
    }

    public int menuFuncionario() {
        System.out.println("\nMENU FUNCIONARIOS");
        System.out.println("1. MENU ALUNOS");
        System.out.println("2. MENU RELATORIOS");
        System.out.println("3. VOLTAR");
        System.out.println("4. SAIR");
        System.out.print("DIGITE SUA OPCAO: ");
        int opc = Integer.parseInt(sc.nextLine());
        return opc;
    }

    public int menuRelatorios() {
        System.out.println("\nMENU RELATÓRIOS");
        System.out.println("1. ANOTAÇÕES TURMA");
        System.out.println("2. ANOTAÇÕES ALUNO");
        System.out.println("3. VIDA ACADÊMICA ALUNO");
        System.out.println("4. VOLTAR");
        System.out.println("5. SAIR");
        System.out.print("DIGITE SUA OPÇÃO: ");
        int opc = Integer.parseInt(sc.nextLine());
        return opc;
    }

    public int menuRegistroProf() {
        System.out.println("\nMENU DE ANOTAÇÕES DAS TURMAS");
        System.out.println("1. REGISTRAR ANOTAÇÃO");
        System.out.println("2. MOSTRAR ANOTAÇÕES");
        System.out.println("3. ALTERAR ANOTAÇÃO");
        System.out.println("4. EXCLUIR ANOTAÇÃO");
        System.out.println("5. GERAR RELATORIO");
        System.out.println("6. VOLTAR");
        System.out.println("7. SAIR");
        System.out.print("DIGITE SUA OPÇÃO: ");
        int opc = Integer.parseInt(sc.nextLine());
        return opc;
    }

    public RegistroProfessor criarRegistroTurma(Usuario userLogado, Turma turma) {
        System.out.print("DIGITE A DISCIPLINA: ");
        String disciplina = sc.nextLine();
        System.out.print("DIGITE O PERIODO (1° BIMESTRE, 1° TRIMESTRE, 1°SEMESTRE . . .): ");
        String periodo = sc.nextLine();
        System.out.print("DIGITE A REVISAO GERAL SOBRE A TURMA: ");
        String revisaoGeral = sc.nextLine();
        RegistroProfessor rp = new RegistroProfessor(userLogado, turma, periodo, disciplina, revisaoGeral, LocalDateTime.now());
        return rp;
    }

    public long escolherRegistro() {
        System.out.print("DIGITE O ID DO REGISTRO ESCOLHIDO: ");
        long opc = Long.parseLong(sc.nextLine());
        return opc;
    }

    public int escolherAtributoRegistro() {
        System.out.println("ESCOLHA O ATRIBUTO QUE QUER ALTERAR");
        System.out.println("1. PERIODO");
        System.out.println("2. DISCIPLINA");
        System.out.println("3. REVISAO GERAL");
        System.out.print("DIGITE SUA OPÇÃO: ");
        int opc = Integer.parseInt(sc.nextLine());
        return opc;
    }

    public int menuRegistroProfDesc() {
        System.out.println("\nMENU DE ANOTAÇÕES DOS ALUNOS");
        System.out.println("1. REGISTRAR ANOTAÇÃO");
        System.out.println("2. MOSTRAR ANOTAÇÕES");
        System.out.println("3. ALTERAR ANOTAÇÃO");
        System.out.println("4. EXCLUIR ANOTAÇÃO");
        System.out.println("5. GERAR RELATORIO");
        System.out.println("6. VOLTAR");
        System.out.println("7. SAIR");
        System.out.print("DIGITE SUA OPÇÃO: ");
        int opc = Integer.parseInt(sc.nextLine());
        return opc;
    }

    public RegistroProfessorDescricao criarRegistroAluno(RegistroProfessor rp, Aluno a) {
        System.out.print("DIGITE SUA OBSERVAÇÃO SOBRE O ALUNO: ");
        String observacao = sc.nextLine();
        RegistroProfessorDescricao rpd = new RegistroProfessorDescricao(rp, a, observacao, LocalDateTime.now());
        return rpd;
    }

    public long escolherRegistroDesc() {
        System.out.print("DIGITE O ID DO REGISTRO ESCOLHIDO: ");
        long opc = Long.parseLong(sc.nextLine());
        return opc;
    }

    public String pegarNovoValorRpd() {
        System.out.print("DIGITE UMA NOVA OBSERVAÇÃO: ");
        String observacao = sc.nextLine();
        return observacao;
    }

    public int menuVidaAcademica() {
        System.out.println("\nMENU DE ANOTAÇÕES SOBRE VIDA ACADEMICA");
        System.out.println("1. REGISTRAR ANOTAÇÃO");
        System.out.println("2. MOSTRAR ANOTAÇÕES");
        System.out.println("3. ALTERAR ANOTAÇÃO");
        System.out.println("4. EXCLUIR ANOTAÇÃO");
        System.out.println("5. GERAR RELATORIO");
        System.out.println("6. VOLTAR");
        System.out.println("7. SAIR");
        System.out.print("DIGITE SUA OPÇÃO: ");
        int opc = Integer.parseInt(sc.nextLine());
        return opc;
    }

    public VidaAcademica criarVidaAcademica(Turma t, Aluno a) {
        System.out.print("DIGITE O TIPO DA ANOTAÇÃO (EVENTOS, ADVERTÊNCIA, MÉRITOS. . . ): ");
        String tipo = sc.nextLine();
        System.out.print("DIGITE A DESCRIÇÃO DA ANOTAÇÃO: ");
        String descricao = sc.nextLine();

        VidaAcademica ac = new VidaAcademica(tipo, a, t, descricao, LocalDateTime.now());
        return ac;
    }

    public long escolherVidaAcademica() {
        System.out.print("\nDIGITE O ID DO REGISTRO ESCOLHIDO: ");
        long opc = Long.parseLong(sc.nextLine());
        return opc;
    }

    public int escolherAtributoVidaAcademica() {
        System.out.println("ESCOLHA O ATRIBUTO QUE QUER ALTERAR");
        System.out.println("1. TIPO");
        System.out.println("2. DESCRIÇÃO");
        System.out.print("DIGITE SUA OPÇÃO: ");
        int opc = Integer.parseInt(sc.nextLine());
        return opc;
    }
}
