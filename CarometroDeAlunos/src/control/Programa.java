package control;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import model.Aluno;
import model.AlunoDAO;
import model.Curso;
import model.CursoDAO;
import model.Escola;
import model.EscolaDAO;
import model.Matricula;
import model.MatriculaDAO;
import model.Pessoa;
import model.PessoaDAO;
import model.RegistroProfessor;
import model.RegistroProfessorDAO;
import model.RegistroProfessorDescricao;
import model.RegistroProfessorDescricaoDAO;
import model.Turma;
import model.TurmaDAO;
import model.Usuario;
import model.UsuarioDAO;
import model.Util;
import model.VidaAcademica;
import model.VidaAcademicaDAO;
import view.GUI;

public class Programa {

    GUI gui = new GUI();
    CursoDAO cursoDAO = new CursoDAO();
    EscolaDAO escolaDAO = new EscolaDAO();
    TurmaDAO turmaDAO = new TurmaDAO(cursoDAO, escolaDAO);
    PessoaDAO pessoaDAO = new PessoaDAO();
    UsuarioDAO usuarioDAO = new UsuarioDAO(pessoaDAO, escolaDAO);
    AlunoDAO alunoDAO = new AlunoDAO();
    MatriculaDAO matriculaDAO = new MatriculaDAO(alunoDAO, turmaDAO);
    RegistroProfessorDAO registroProfDAO = new RegistroProfessorDAO(usuarioDAO, turmaDAO);
    RegistroProfessorDescricaoDAO registroProfDescDAO = new RegistroProfessorDescricaoDAO(registroProfDAO, alunoDAO);
    VidaAcademicaDAO vidaAcademicaDAO = new VidaAcademicaDAO(alunoDAO, turmaDAO);

    public Programa() {
        int opcLogin = 0;

        //LOOP DE BOAS VINDAS
        while (opcLogin != 2) {
            try {
                opcLogin = gui.menuBoasVindas();

                switch (opcLogin) {
                    //FAZER LOGIN
                    case 1:
                        Usuario login = gui.pegarLogin();
                        login.setSenha(usuarioDAO.criptografarSenha(login.getSenha()));
                        Usuario logado = usuarioDAO.verificarLoginUsuario(login);

                        //VERIFICAR SE O LOGIN ESTA CERTO
                        if (logado != null) {
                            System.out.println("LOGIN REALIZADO COM SUCESSO");
                            Util.setUsuarioLogado(logado);

                            System.out.println("\nBEM VINDO " + Util.getUsuarioLogado().getPessoa().getNome().toUpperCase()
                                    + " - " + Util.getUsuarioLogado().getTipo().toUpperCase() + " - ("
                                    + Util.getUsuarioLogado().getEscola().getNome() + ")");

                            Escola escolaUser = Util.getUsuarioLogado().getEscola();

                            //VERIRICA O TIPO DE USUARIO QUE FOI LOGADO
                            if (Util.getUsuarioLogado().getTipo().equals("ADMINISTRADOR GERAL")) {
                                int opcAdmGeral = 0;

                                //LOOP DO MENU DO ADM GERAL
                                while (opcAdmGeral != 4) {
                                    try {
                                        opcAdmGeral = gui.menuAdmGeral();

                                        switch (opcAdmGeral) {
                                            //CRUD ESCOLA
                                            case 1:
                                                int opcCrudEscola = 0;

                                                //LOOP CRUD ESCOLA
                                                while (opcCrudEscola != 6) {
                                                    try {
                                                        opcCrudEscola = gui.crudEscola();

                                                        switch (opcCrudEscola) {
                                                            //CRIAR ESCOLA
                                                            case 1:
                                                                Escola escola = gui.criarEscola();

                                                                if (escolaDAO.adicionarEscola(escola)) {
                                                                    System.out.println("\nESCOLA CRIADA COM SUCESSO");
                                                                } else {
                                                                    System.out.println("\nERRO AO CRIAR ESCOLA");
                                                                }
                                                                break;
                                                            //MOSTRAR ESCOLAS
                                                            case 2:
                                                                List<Escola> escolas = escolaDAO.listarEscolas();

                                                                if (!escolas.isEmpty()) {
                                                                    System.out.println("\nLISTA DE ESCOLAS: ");
                                                                    for (Escola es : escolas) {
                                                                        System.out.println(es);
                                                                    }
                                                                } else {
                                                                    System.out.println("\nNENHUMA ESCOLA CADASTRADAS");
                                                                }
                                                                break;
                                                            //ALTERAR ESCOLA
                                                            case 3:
                                                                escolas = escolaDAO.listarEscolas();

                                                                if (!escolas.isEmpty()) {
                                                                    System.out.println("\nLISTA DE ESCOLAS: ");
                                                                    for (Escola e : escolas) {
                                                                        System.out.println(e);
                                                                    }

                                                                    long idBuscaAlterar = gui.escolherEscola();
                                                                    Escola escolaAlterar = escolaDAO.buscarEscola(idBuscaAlterar);

                                                                    if (escolaAlterar != null) {
                                                                        System.out.println("\nESCOLA ESCOLHIDA: \n" + escolaAlterar);

                                                                        int atrAlterar = gui.escolherAtributoEscola();

                                                                        if (atrAlterar < 1 || atrAlterar > 3) {
                                                                            System.out.println("\nOPÇÃO INVÁLIDA");
                                                                        } else {
                                                                            String novoValor = gui.pegarNovoValorAtributo();
                                                                            String coluna;

                                                                            if (atrAlterar == 1) {
                                                                                escolaAlterar.setNome(novoValor);
                                                                                coluna = "NOME";
                                                                            } else if (atrAlterar == 2) {
                                                                                escolaAlterar.setCidade(novoValor);
                                                                                coluna = "CIDADE";
                                                                            } else {
                                                                                escolaAlterar.setTelefone(novoValor);
                                                                                coluna = "TELEFONE";
                                                                            }

                                                                            if (escolaDAO.alterarEscola(escolaAlterar, coluna)) {
                                                                                System.out.println("\nESCOLA ALTERADA COM SUCESSO");
                                                                            } else {
                                                                                System.out.println("\nNÃO FOI POSSÍVEL ALTERAR A ESCOLA");
                                                                            }
                                                                        }
                                                                    } else {
                                                                        System.out.println("\nID DE ESCOLA INVÁLIDO");
                                                                    }
                                                                } else {
                                                                    System.out.println("\nNENHUMA ESCOLA CADASTRADAS");
                                                                }
                                                                break;
                                                            //EXCLUIR ESCOLA
                                                            case 4:
                                                                escolas = escolaDAO.listarEscolas();

                                                                if (!escolas.isEmpty()) {
                                                                    System.out.println("\nLISTA DE ESCOLAS: ");
                                                                    for (Escola es : escolas) {
                                                                        System.out.println(es);
                                                                    }

                                                                    long idBuscaExcluir = gui.escolherEscola();
                                                                    Escola escolaExcluir = escolaDAO.buscarEscola(idBuscaExcluir);

                                                                    if (escolaExcluir != null) {
                                                                        System.out.println("\nESCOLA ESCOLHIDA: \n" + escolaExcluir);

                                                                        if (escolaDAO.excluirEscola(escolaExcluir)) {
                                                                            System.out.println("\nESCOLA EXCLUÍDA COM SUCESSO");
                                                                        } else {
                                                                            System.out.println("\nNÃO FOI POSSÍVEL EXCLUIR A ESCOLA ESCOLHIDA");
                                                                        }
                                                                    } else {
                                                                        System.out.println("\nID DE ESCOLA INVÁLIDO");
                                                                    }
                                                                } else {
                                                                    System.out.println("\nNENHUMA ESCOLA CADASTRADAS");
                                                                }
                                                                break;
                                                            //VOLTAR PARA O MENU ANTERIOR
                                                            case 5:
                                                                opcCrudEscola = 6;
                                                                break;
                                                            //ENCERRAR O PROGRAMA
                                                            case 6:
                                                                System.out.println("\nENCERRANDO PROGRAMA. . .");
                                                                opcCrudEscola = 6;
                                                                opcAdmGeral = 4;
                                                                opcLogin = 2;
                                                                break;
                                                            default:
                                                                System.out.println("\nOPÇÃO INVÁLIDA");
                                                        }
                                                    } catch (NumberFormatException e) {
                                                        System.out.println("\nENTRADA INVÁLIDA!");
                                                    }
                                                }
                                                break;
                                            //CRUD USUARIO
                                            case 2:
                                                int opcCrudUsuario = 0;

                                                //LOOP CRUD USUARIOS
                                                while (opcCrudUsuario != 6) {
                                                    try {
                                                        opcCrudUsuario = gui.crudUsuario();

                                                        switch (opcCrudUsuario) {
                                                            //CRIAR USUARIO
                                                            case 1:
                                                                List<Pessoa> pessoas = pessoaDAO.listarPessoas();

                                                                if (!pessoas.isEmpty()) {
                                                                    System.out.println("\nLISTA DE PESSOAS: ");
                                                                    for (Pessoa p : pessoas) {
                                                                        System.out.println(p);
                                                                    }

                                                                    long pessoaEscolhida = gui.escolherPessoa();
                                                                    boolean user = false;
                                                                    Pessoa pessoa = null;

                                                                    if (pessoaEscolhida == 0) {
                                                                        pessoa = gui.criarPessoa();

                                                                        if (pessoaDAO.adicionarPessoa(pessoa)) {
                                                                            System.out.println("\nPESSOA CRIADA COM SUCESSO");
                                                                        } else {
                                                                            System.out.println("\nERRO AO CRIAR PESSOA");
                                                                        }
                                                                    } else if (pessoaDAO.buscarPessoa(pessoaEscolhida) != null) {
                                                                        pessoa = pessoaDAO.buscarPessoa(pessoaEscolhida);
                                                                        user = true;
                                                                    } else {
                                                                        System.out.println("\nID DE PESSOA INVÁLIDO");
                                                                    }

                                                                    if (user) {
                                                                        Escola escola = escolaDAO.buscarEscola(escolaUser.getId());

                                                                        if (escola != null) {
                                                                            int t = gui.escolherTipoUsuario();

                                                                            if (t < 1 || t > 2) {
                                                                                System.out.println("\nTIPO DE USUÁRIO INVÁLIDO");
                                                                            } else {
                                                                                String tipo;

                                                                                if (t == 1) {
                                                                                    tipo = "ADMINISTRADOR DE ESCOLA";
                                                                                } else {
                                                                                    tipo = "FUNCIONARIO";
                                                                                }

                                                                                Usuario u = gui.criarUsuario(pessoa, escola, tipo);
                                                                                u.setSenha(usuarioDAO.criptografarSenha(u.getSenha()));

                                                                                if (usuarioDAO.adicionarUsuario(u)) {
                                                                                    System.out.println("\nUSUÁRIO CRIADO COM SUCESSO");
                                                                                } else {
                                                                                    System.out.println("\nERRO AO CRIAR USUÁRIO");
                                                                                }
                                                                            }
                                                                        } else {
                                                                            System.out.println("\nID DE ESCOLA INVÁLIDO!");
                                                                        }
                                                                    }
                                                                } else {
                                                                    System.out.println("\nNENHUMA PESSOA CADASTRADA");
                                                                }
                                                                break;
                                                            //MOSTRAR USUARIOS
                                                            case 2:
                                                                List<Usuario> usuarios = usuarioDAO.listarUsuarios(escolaUser);

                                                                if (!usuarios.isEmpty()) {
                                                                    System.out.println("\nLISTA DE USUÁRIOS: ");
                                                                    for (Usuario u : usuarios) {
                                                                        System.out.println(u);
                                                                    }
                                                                } else {
                                                                    System.out.println("\nNENHUM USUÁRIO CADASTRADO");
                                                                }
                                                                break;
                                                            //ALTERAR USUARIO
                                                            case 3:
                                                                usuarios = usuarioDAO.listarUsuarios(escolaUser);

                                                                if (!usuarios.isEmpty()) {
                                                                    System.out.println("\nLISTA DE USUÁRIOS: ");
                                                                    for (Usuario u : usuarios) {
                                                                        System.out.println(u);
                                                                    }

                                                                    long idUserAlterar = gui.escolherUsuario();
                                                                    Usuario usuarioAlterar = usuarioDAO.buscarUsuario(idUserAlterar, escolaUser);

                                                                    if (usuarioAlterar != null) {
                                                                        System.out.println("\nUSUÁRIO ESCOLHIDO: \n" + usuarioAlterar);

                                                                        int atrAlterar = gui.escolherAtributoUsuario();

                                                                        if (atrAlterar < 1 || atrAlterar > 2) {
                                                                            System.out.println("\nOPÇÃO INVÁLIDA");
                                                                        } else {
                                                                            String novoValor = gui.pegarNovoValorAtributo();
                                                                            String coluna;

                                                                            if (atrAlterar == 1) {
                                                                                usuarioAlterar.setLogin(novoValor);
                                                                                coluna = "LOGIN";
                                                                            } else {
                                                                                usuarioAlterar.setSenha(usuarioDAO.criptografarSenha(novoValor));
                                                                                coluna = "SENHA";
                                                                            }

                                                                            if (usuarioDAO.alterarUsuario(usuarioAlterar, coluna)) {
                                                                                System.out.println("\nUSUÁRIO ALTERADO COM SUCESSO");
                                                                            } else {
                                                                                System.out.println("\nNÃO FOI POSSÍVEL ALTERAR O USUARIO");
                                                                            }
                                                                        }
                                                                    } else {
                                                                        System.out.println("\nID DE USUÁRIO INVÁLIDO");
                                                                    }
                                                                } else {
                                                                    System.out.println("\nNENHUM USUÁRIO CADASTRADO");
                                                                }
                                                                break;
                                                            //EXCLUIR USUARIO
                                                            case 4:
                                                                usuarios = usuarioDAO.listarUsuarios(escolaUser);

                                                                if (!usuarios.isEmpty()) {
                                                                    System.out.println("\nLISTA DE USUÁRIOS: ");
                                                                    for (Usuario u : usuarios) {
                                                                        System.out.println(u);
                                                                    }

                                                                    long idUserExcluir = gui.escolherUsuario();
                                                                    Usuario usuarioExcluir = usuarioDAO.buscarUsuario(idUserExcluir, escolaUser);

                                                                    if (usuarioExcluir != null) {
                                                                        System.out.println("\nUSUÁRIO ESCOLHIDO: \n" + usuarioExcluir);

                                                                        if (usuarioDAO.excluirUsuario(usuarioExcluir)) {
                                                                            System.out.println("\nUSUÁRIO EXCLUÍDO COM SUCESSO");
                                                                        } else {
                                                                            System.out.println("\nNÃO FOI POSSÍVEL EXCLUIR O USUÁRIO ESCOLHIDA");
                                                                        }
                                                                    } else {
                                                                        System.out.println("\nID DE USUÁRIO INVÁLIDO");
                                                                    }
                                                                } else {
                                                                    System.out.println("\nNENHUM USUÁRIO CADASTRADO");
                                                                }
                                                                break;
                                                            //VOLTAR MENU ANTERIOR
                                                            case 5:
                                                                opcCrudUsuario = 6;
                                                                break;
                                                            //ENCERRAR PROGRAMA
                                                            case 6:
                                                                System.out.println("\nENCERRANDO PROGRAMA. . .");
                                                                opcCrudUsuario = 6;
                                                                opcAdmGeral = 4;
                                                                opcLogin = 2;
                                                                break;
                                                            default:
                                                                System.out.println("\nOPÇÃO INVÁLIDA");
                                                        }
                                                    } catch (NumberFormatException e) {
                                                        System.out.println("\nENTRADA INVÁLIDA!");
                                                    } catch (NullPointerException e) {
                                                        System.out.println("\nERRO NA INTERAÇÃO COM O BANCO");
                                                    } catch (DateTimeParseException e) {
                                                        System.out.println("\nDATA DE NASCIMENTO INFORMADA FORA DO PADRÃO PEDIDO");
                                                    }
                                                }
                                                break;
                                            //VOLTAR PARA O MENU ANTERIOR
                                            case 3:
                                                opcAdmGeral = 4;
                                                break;
                                            //ENCERRAR O PROGRAMA
                                            case 4:
                                                System.out.println("\nENCERRANDO PROGRAMA. . .");
                                                opcAdmGeral = 4;
                                                opcLogin = 2;
                                                break;
                                            default:
                                                System.out.println("\nOPÇÃO INVÁLIDA!");
                                        }
                                    } catch (NumberFormatException e) {
                                        System.out.println("\nENTRADA INVÁLIDA!");
                                    }
                                }
                                //VERIRICA O TIPO DE USUARIO QUE FOI LOGADO
                            } else if (Util.getUsuarioLogado().getTipo().equals("ADMINISTRADOR DE ESCOLA")) {
                                int opcAdmEscola = 0;

                                //LOOP DO MENU DO ADM DE ESCOLA
                                while (opcAdmEscola != 8) {
                                    try {
                                        opcAdmEscola = gui.menuAdmEscola();

                                        switch (opcAdmEscola) {
                                            //CRUD ESCOLAS
                                            case 1:
                                                int opcCrudEscola = 0;

                                                //LOOP CRUD ESCOLA
                                                while (opcCrudEscola != 6) {
                                                    try {
                                                        opcCrudEscola = gui.crudEscola();

                                                        switch (opcCrudEscola) {
                                                            //CRIAR ESCOLA
                                                            case 1:
                                                                Escola escola = gui.criarEscola();

                                                                if (escolaDAO.adicionarEscola(escola)) {
                                                                    System.out.println("\nESCOLA CRIADA COM SUCESSO");
                                                                } else {
                                                                    System.out.println("\nERRO AO CRIAR ESCOLA");
                                                                }
                                                                break;
                                                            //MOSTRAR ESCOLAS
                                                            case 2:
                                                                List<Escola> escolas = escolaDAO.listarEscolas();

                                                                if (!escolas.isEmpty()) {
                                                                    System.out.println("\nLISTA DE ESCOLAS: ");
                                                                    for (Escola es : escolas) {
                                                                        System.out.println(es);
                                                                    }
                                                                } else {
                                                                    System.out.println("\nNENHUMA ESCOLA CADASTRADAS");
                                                                }
                                                                break;
                                                            //ALTERAR ESCOLA
                                                            case 3:
                                                                escolas = escolaDAO.listarEscolas();

                                                                if (!escolas.isEmpty()) {
                                                                    System.out.println("\nLISTA DE ESCOLAS: ");
                                                                    for (Escola es : escolas) {
                                                                        System.out.println(es);
                                                                    }

                                                                    long idBuscaAlterar = gui.escolherEscola();
                                                                    Escola escolaAlterar = escolaDAO.buscarEscola(idBuscaAlterar);

                                                                    if (escolaAlterar != null) {
                                                                        System.out.println("\nESCOLA ESCOLHIDA: \n" + escolaAlterar);

                                                                        int atrAlterar = gui.escolherAtributoEscola();

                                                                        if (atrAlterar < 1 || atrAlterar > 3) {
                                                                            System.out.println("\nOPÇÃO INVÁLIDA");
                                                                        } else {
                                                                            String novoValor = gui.pegarNovoValorAtributo();
                                                                            String coluna;

                                                                            if (atrAlterar == 1) {
                                                                                escolaAlterar.setNome(novoValor);
                                                                                coluna = "NOME";
                                                                            } else if (atrAlterar == 2) {
                                                                                escolaAlterar.setCidade(novoValor);
                                                                                coluna = "CIDADE";
                                                                            } else {
                                                                                escolaAlterar.setTelefone(novoValor);
                                                                                coluna = "TELEFONE";
                                                                            }

                                                                            if (escolaDAO.alterarEscola(escolaAlterar, coluna)) {
                                                                                System.out.println("\nESCOLA ALTERADA COM SUCESSO");
                                                                            } else {
                                                                                System.out.println("\nNÃO FOI POSSÍVEL ALTERAR A ESCOLA");
                                                                            }
                                                                        }
                                                                    } else {
                                                                        System.out.println("\nID DE ESCOLA INVÁLIDO");
                                                                    }
                                                                } else {
                                                                    System.out.println("\nNENHUMA ESCOLA CADASTRADAS");
                                                                }
                                                                break;
                                                            //EXCLUIR ESCOLA
                                                            case 4:
                                                                escolas = escolaDAO.listarEscolas();

                                                                if (!escolas.isEmpty()) {
                                                                    System.out.println("\nLISTA DE ESCOLAS: ");
                                                                    for (Escola es : escolas) {
                                                                        System.out.println(es);
                                                                    }

                                                                    long idBuscaExcluir = gui.escolherEscola();
                                                                    Escola escolaExcluir = escolaDAO.buscarEscola(idBuscaExcluir);

                                                                    if (escolaExcluir != null) {
                                                                        System.out.println("\nESCOLA ESCOLHIDA: \n" + escolaExcluir);

                                                                        if (escolaDAO.excluirEscola(escolaExcluir)) {
                                                                            System.out.println("\nESCOLA EXCLUÍDA COM SUCESSO");
                                                                        } else {
                                                                            System.out.println("\nNÃO FOI POSSÍVEL EXCLUIR A ESCOLA ESCOLHIDA");
                                                                        }

                                                                    } else {
                                                                        System.out.println("\nID DE ESCOLA INVÁLIDO");
                                                                    }
                                                                } else {
                                                                    System.out.println("\nNENHUMA ESCOLA CADASTRADAS");
                                                                }
                                                                break;
                                                            //VOLTAR PARA O MENU ANTERIOR
                                                            case 5:
                                                                opcCrudEscola = 6;
                                                                break;
                                                            //ENCERRAR O PROGRAMA
                                                            case 6:
                                                                System.out.println("\nENCERRANDO PROGRAMA. . .");
                                                                opcCrudEscola = 6;
                                                                opcAdmEscola = 8;
                                                                opcLogin = 2;
                                                                break;
                                                            default:
                                                                System.out.println("\nOPÇÃO INVÁLIDA");
                                                        }
                                                    } catch (NumberFormatException e) {
                                                        System.out.println("\nENTRADA INVÁLIDA!");
                                                    } catch (NullPointerException e) {
                                                        System.out.println("\nERRO NA INTERAÇÃO COM O BANCO");
                                                    }
                                                }
                                                break;
                                            //CRUD CURSOS
                                            case 2:
                                                int opcCrudCurso = 0;

                                                if (escolaUser != null) {
                                                    //LOOP CURSOS
                                                    while (opcCrudCurso != 6) {
                                                        try {
                                                            opcCrudCurso = gui.crudCurso();
                                                            switch (opcCrudCurso) {
                                                                //CRIAR CURSO
                                                                case 1:
                                                                    int tipoCurso = gui.escolherTipoCurso();

                                                                    if (tipoCurso < 1 || tipoCurso > 3) {
                                                                        System.out.println("\nTIPO DE CURSO INVÁLIDO");
                                                                    } else {
                                                                        String tipo;

                                                                        if (tipoCurso == 1) {
                                                                            tipo = "SUPERIOR";
                                                                        } else if (tipoCurso == 2) {
                                                                            tipo = "INTEGRADO";
                                                                        } else {
                                                                            tipo = "CONCOMITANTE";
                                                                        }

                                                                        Curso c = gui.criarCurso(tipo);
                                                                        if (cursoDAO.adicionarCurso(c)) {
                                                                            System.out.println("\nCURSO CRIADO COM SUCESSO");
                                                                        } else {
                                                                            System.out.println("\nNÃO FOI POSSÍVEL CRIAR CURSO");
                                                                        }
                                                                    }
                                                                    break;
                                                                //MOSTRAR CURSOS
                                                                case 2:
                                                                    List<Curso> cursos = cursoDAO.listarCursos(escolaUser);

                                                                    if (!cursos.isEmpty()) {
                                                                        System.out.println("\nLISTA DE CURSOS: ");
                                                                        for (Curso c : cursos) {
                                                                            System.out.println(c);
                                                                        }
                                                                    } else {
                                                                        System.out.println("\nNENHUM CURSO CADASTRADO NA SUA ESCOLA");
                                                                    }
                                                                    break;
                                                                //ALTERAR CURSO
                                                                case 3:
                                                                    cursos = cursoDAO.listarCursos(escolaUser);

                                                                    if (!cursos.isEmpty()) {
                                                                        System.out.println("\nLISTA DE CURSOS: ");
                                                                        for (Curso c : cursos) {
                                                                            System.out.println(c);
                                                                        }

                                                                        long idCursoAlterar = gui.escolherCurso();
                                                                        Curso cursoAlterar = cursoDAO.filtrarCursos(idCursoAlterar, escolaUser);

                                                                        if (cursoAlterar != null) {
                                                                            System.out.println("\nCURSO ESCOLHIDO: \n" + cursoAlterar);
                                                                            int atrAlterar = gui.escolherAtributoCurso();

                                                                            if (atrAlterar < 1 || atrAlterar > 3) {
                                                                                System.out.println("\nOPÇÃO INVÁLIDA");
                                                                            } else {
                                                                                String novoValor;
                                                                                String coluna;

                                                                                if (atrAlterar == 1) {
                                                                                    novoValor = gui.pegarNovoValorAtributo();
                                                                                    cursoAlterar.setNome(novoValor);
                                                                                    coluna = "NOME";
                                                                                } else if (atrAlterar == 2) {
                                                                                    novoValor = gui.pegarNovoValorAtributo();
                                                                                    cursoAlterar.setSigla(novoValor);
                                                                                    coluna = "SIGLA";
                                                                                } else {
                                                                                    int tipoCursoAlterar = gui.escolherTipoCurso();

                                                                                    if (tipoCursoAlterar == 1) {
                                                                                        novoValor = "SUPERIOR";
                                                                                    } else if (tipoCursoAlterar == 2) {
                                                                                        novoValor = "INTEGRADO";
                                                                                    } else {
                                                                                        novoValor = "CONCOMITANTE";
                                                                                    }

                                                                                    cursoAlterar.setTipo(novoValor);
                                                                                    coluna = "TIPO";
                                                                                }

                                                                                if (cursoDAO.alterarCurso(cursoAlterar, coluna)) {
                                                                                    System.out.println("\nCURSO ALTERADO COM SUCESSO");
                                                                                } else {
                                                                                    System.out.println("\nNÃO FOI POSSÍVEL ALTERAR O CURSO");
                                                                                }
                                                                            }
                                                                        } else {
                                                                            System.out.println("\nID DE CURSO INVÁLIDO");
                                                                        }
                                                                    } else {
                                                                        System.out.println("\nNENHUM CURSO CADASTRADO NA SUA ESCOLA");
                                                                    }
                                                                    break;
                                                                //EXCLUIR CURSO
                                                                case 4:
                                                                    cursos = cursoDAO.listarCursos(escolaUser);

                                                                    if (!cursos.isEmpty()) {
                                                                        System.out.println("\nLISTA DE CURSOS: ");
                                                                        for (Curso c : cursos) {
                                                                            System.out.println(c);
                                                                        }

                                                                        long idCursoExcluir = gui.escolherCurso();
                                                                        Curso cursoExcluir = cursoDAO.filtrarCursos(idCursoExcluir, escolaUser);

                                                                        if (cursoExcluir != null) {
                                                                            System.out.println("\nCURSO ESCOLHIDO: \n" + cursoExcluir);

                                                                            if (cursoDAO.excluirCurso(cursoExcluir)) {
                                                                                System.out.println("\nCURSO EXCLUÍDO COM SUCESSO");
                                                                            } else {
                                                                                System.out.println("\nNÃO FOI POSSÍVEL EXCLUIR O CURSO ESCOLHIDO");
                                                                            }

                                                                        } else {
                                                                            System.out.println("\nID DE CURSO INVÁLIDO");
                                                                        }
                                                                    } else {
                                                                        System.out.println("\nNENHUM CURSO CADASTRADO NA SUA ESCOLA");
                                                                    }
                                                                    break;
                                                                //VOLTAR PARA O MENU ANTERIOR
                                                                case 5:
                                                                    opcCrudCurso = 6;
                                                                    break;
                                                                //ENCERRAR O PROGRAMA
                                                                case 6:
                                                                    System.out.println("\nENCERRANDO PROGRAMA. . .");
                                                                    opcCrudCurso = 6;
                                                                    opcAdmEscola = 8;
                                                                    opcLogin = 2;
                                                                    break;
                                                                default:
                                                                    System.out.println("\nOPÇÃO INVÁLIDA");
                                                            }
                                                        } catch (NumberFormatException e) {
                                                            System.out.println("\nENTRADA INVÁLIDA!");
                                                        } catch (NullPointerException e) {
                                                            System.out.println("\nERRO NA INTERAÇÃO COM O BANCO");
                                                        }
                                                    }
                                                } else {
                                                    System.out.println("\nUSUÁRIO PRECISA ESTAR VINCULADO A UMA ESCOLA PARA ACESSAR O MENU DE CURSOS");
                                                }
                                                break;
                                            //CRUD TURMAS
                                            case 3:
                                                int opcCrudTurma = 0;

                                                if (escolaUser != null) {
                                                    //LOOP CURSOS
                                                    while (opcCrudTurma != 6) {
                                                        try {
                                                            opcCrudTurma = gui.crudTurma();

                                                            switch (opcCrudTurma) {
                                                                //CRIAR TURMA
                                                                case 1:
                                                                    List<Curso> cursos = cursoDAO.listarCursos(escolaUser);

                                                                    if (!cursos.isEmpty()) {
                                                                        System.out.println("\nLISTA DE CURSOS: ");
                                                                        for (Curso c : cursos) {
                                                                            System.out.println(c);
                                                                        }

                                                                        long idCursoEscolhido = gui.escolherCurso();
                                                                        Curso cursoEscolhido = cursoDAO.filtrarCursos(idCursoEscolhido, escolaUser);

                                                                        if (cursoEscolhido != null) {
                                                                            System.out.println("\nCURSO ESCOLHIDO: \n" + cursoEscolhido);
                                                                            Turma turma = gui.criarTurma(cursoEscolhido, escolaUser);

                                                                            if (turmaDAO.adicionarTurma(turma)) {
                                                                                System.out.println("\nTURMA CRIADA COM SUCESSO");
                                                                            } else {
                                                                                System.out.println("\nNÃO FOI POSSÍVEL CRIAR TURMA");
                                                                            }
                                                                        } else {
                                                                            System.out.println("\nID DE CURSO INVÁLIDO");
                                                                        }
                                                                    } else {
                                                                        System.out.println("\nNÃO EXISTE CURSOS PARA CADASTRAR UMA TURMA");
                                                                    }
                                                                    break;
                                                                //MOSTRAR TURMAS
                                                                case 2:
                                                                    List<Turma> turmas = turmaDAO.listarTurmas(escolaUser);

                                                                    if (!turmas.isEmpty()) {
                                                                        System.out.println("\nLISTA DE TURMAS: ");
                                                                        for (Turma t : turmas) {
                                                                            System.out.println(t);
                                                                        }
                                                                    } else {
                                                                        System.out.println("\nNENHUMA TURMA CADASTRADA NA SUA ESCOLA");
                                                                    }
                                                                    break;
                                                                //ALTERAR TURMA
                                                                case 3:
                                                                    turmas = turmaDAO.listarTurmas(escolaUser);

                                                                    if (!turmas.isEmpty()) {
                                                                        System.out.println("\nLISTA DE TURMAS: ");
                                                                        for (Turma t : turmas) {
                                                                            System.out.println(t);
                                                                        }

                                                                        long idTurmaAlterar = gui.escolherTurma();
                                                                        Turma turmaAlterar = turmaDAO.buscarTurma(idTurmaAlterar, escolaUser);

                                                                        if (turmaAlterar != null) {
                                                                            System.out.println("\nTURMA ESCOLHIDA: \n" + turmaAlterar);
                                                                            int atrAlterar = gui.escolherAtributoTurma();

                                                                            if (atrAlterar < 1 || atrAlterar > 3) {
                                                                                System.out.println("\nOPÇÃO INVÁLIDA");
                                                                            } else {
                                                                                String novoValor;
                                                                                String coluna;

                                                                                if (atrAlterar == 1) {
                                                                                    novoValor = gui.pegarNovoValorAtributo();
                                                                                    turmaAlterar.setNome(novoValor);
                                                                                    coluna = "NOME";
                                                                                } else if (atrAlterar == 2) {
                                                                                    novoValor = gui.pegarNovoValorAtributo();
                                                                                    turmaAlterar.setPeriodo(novoValor);
                                                                                    coluna = "PERIODO";
                                                                                } else {
                                                                                    int opcStatus = gui.pegarNovoValorStatus();
                                                                                    coluna = "STATUS";

                                                                                    if (opcStatus < 1 || opcStatus > 2) {
                                                                                        System.out.println("\nOPÇÃO INVÁLIDA");
                                                                                    } else {
                                                                                        if (opcStatus == 1) {
                                                                                            turmaAlterar.setStatus("ATIVO");
                                                                                        } else {
                                                                                            turmaAlterar.setStatus("INATIVO");
                                                                                        }
                                                                                    }
                                                                                }

                                                                                if (turmaDAO.alterarTurma(turmaAlterar, coluna)) {
                                                                                    System.out.println("\nTURMA ALTERADA COM SUCESSO");
                                                                                } else {
                                                                                    System.out.println("\nNÃO FOI POSSÍVEL ALTERAR A TURMA");
                                                                                }
                                                                            }
                                                                        } else {
                                                                            System.out.println("\nID DE TURMA INVÁLIDO");
                                                                        }
                                                                    } else {
                                                                        System.out.println("\nNENHUMA TURMA CADASTRADA NA SUA ESCOLA");
                                                                    }
                                                                    break;
                                                                //EXCLUIR TURMA
                                                                case 4:
                                                                    turmas = turmaDAO.listarTurmas(escolaUser);

                                                                    if (!turmas.isEmpty()) {
                                                                        System.out.println("\nLISTA DE TURMAS: ");
                                                                        for (Turma t : turmas) {
                                                                            System.out.println(t);
                                                                        }

                                                                        long idTurmaExcluir = gui.escolherTurma();
                                                                        Turma turmaExcluir = turmaDAO.buscarTurma(idTurmaExcluir, escolaUser);

                                                                        if (turmaExcluir != null) {
                                                                            System.out.println("\nTURMA ESCOLHIDA: \n" + turmaExcluir);

                                                                            if (turmaDAO.excluirTurma(turmaExcluir)) {
                                                                                System.out.println("\nTURMA EXCLUÍDA COM SUCESSO");
                                                                            } else {
                                                                                System.out.println("\nNÃO FOI POSSÍVEL EXCLUIR A TURMA ESCOLHIDA");
                                                                            }
                                                                        } else {
                                                                            System.out.println("\nID DE TURMA INVÁLIDO");
                                                                        }
                                                                    } else {
                                                                        System.out.println("\nNENHUMA TURMA CADASTRADA NA SUA ESCOLA");
                                                                    }
                                                                    break;
                                                                //VOLTAR PARA O MENU ANTERIOR
                                                                case 5:
                                                                    opcCrudTurma = 6;
                                                                    break;
                                                                //ENCERRAR O PROGRAMA
                                                                case 6:
                                                                    System.out.println("\nENCERRANDO PROGRAMA. . .");
                                                                    opcCrudTurma = 6;
                                                                    opcAdmEscola = 8;
                                                                    opcLogin = 2;
                                                                    break;
                                                                default:
                                                                    System.out.println("\nOPÇÃO INVÁLIDA");
                                                            }
                                                        } catch (NumberFormatException e) {
                                                            System.out.println("\nENTRADA INVÁLIDA!");
                                                        } catch (NullPointerException e) {
                                                            System.out.println("\nERRO NA INTERAÇÃO COM O BANCO");
                                                        }
                                                    }
                                                } else {
                                                    System.out.println("\nUSUÁRIO PRECISA ESTAR VINCULADO A UMA ESCOLA PARA ACESSAR O MENU DE TURMAS");
                                                }
                                                break;
                                            //CRUD ALUNOS
                                            case 4:
                                                int opcCrudAluno = 0;

                                                if (escolaUser != null) {
                                                    //LOOP ALUNOS
                                                    while (opcCrudAluno != 6) {
                                                        try {
                                                            opcCrudAluno = gui.crudAluno();

                                                            switch (opcCrudAluno) {
                                                                //CRIAR ALUNO
                                                                case 1:
                                                                    int modoCriarAluno = gui.modoCriarAluno();

                                                                    if (modoCriarAluno < 1 || modoCriarAluno > 2) {
                                                                        System.out.println("\nOPÇÃO INVÁLIDA");
                                                                    } else if (modoCriarAluno == 1) {
                                                                        Aluno aluno = gui.criarAluno();

                                                                        if (alunoDAO.adicionarAluno(aluno)) {
                                                                            System.out.println("\nALUNO CADASTRADO COM SUCESSO");
                                                                        } else {
                                                                            System.out.println("\nNÃO FOI POSSÍVEL CADASTRAR ALUNO");
                                                                        }
                                                                    } else {
                                                                        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                                                                        Path pathDir = Paths.get("./ImportacaoAlunos");
                                                                        Path pathArq = Paths.get("./ImportacaoAlunos/alunos.txt");

                                                                        try {
                                                                            if (!Files.exists(pathDir)) {
                                                                                Files.createDirectory(pathDir);
                                                                            }

                                                                            if (!Files.exists(pathArq)) {
                                                                                Files.createFile(pathArq);
                                                                            }

                                                                            if (gui.importacaoAluno()) {
                                                                                List<String> linhas = Files.readAllLines(pathArq);

                                                                                for (String linha : linhas) {
                                                                                    String infoAluno[] = linha.split(" \\| ");

                                                                                    String nome = infoAluno[0];
                                                                                    String cpf = infoAluno[1];
                                                                                    LocalDate nascimento = LocalDate.parse(infoAluno[2], dtf);
                                                                                    String telefone = infoAluno[3];
                                                                                    String email = infoAluno[4];

                                                                                    Aluno a = new Aluno(nome, cpf, nascimento, telefone, email, LocalDateTime.now());

                                                                                    if (alunoDAO.adicionarAluno(a)) {
                                                                                        System.out.println("\nALUNO CADASTRADO COM SUCESSO");
                                                                                    } else {
                                                                                        System.out.println("\nNÃO FOI POSSÍVEL CADASTRAR ALUNO");
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                System.out.println("\nIMPORTAÇÃO DE ALUNO NÃO FOI CONCLUIDA");
                                                                            }
                                                                        } catch (IOException e) {
                                                                            System.out.println("ERRO NA INTERAÇÃO COM O ARQUIVO ALUNO.TXT");
                                                                        }
                                                                    }
                                                                    break;
                                                                //MOSTRAR ALUNOS
                                                                case 2:
                                                                    List<Aluno> alunos = alunoDAO.listarAlunos(escolaUser);

                                                                    if (!alunos.isEmpty()) {
                                                                        System.out.println("\nLISTA DE ALUNOS: ");
                                                                        for (Aluno a : alunos) {
                                                                            System.out.println(a);
                                                                        }
                                                                    } else {
                                                                        System.out.println("\nNENHUM ALUNO CADASTRADO NA SUA ESCOLA");
                                                                    }
                                                                    break;
                                                                //ALTERAR ALUNO
                                                                case 3:
                                                                    alunos = alunoDAO.listarAlunos(escolaUser);

                                                                    if (!alunos.isEmpty()) {
                                                                        System.out.println("\nLISTA DE ALUNOS: ");
                                                                        for (Aluno a : alunos) {
                                                                            System.out.println(a);
                                                                        }

                                                                        long idAlunoAlterar = gui.escolherAluno();
                                                                        Aluno alunoAlterar = alunoDAO.filtrarAlunos(idAlunoAlterar, escolaUser);

                                                                        if (alunoAlterar != null) {
                                                                            System.out.println("\nALUNO ESCOLHIDO: \n" + alunoAlterar);
                                                                            int atrAlterar = gui.escolherAtributoAluno();

                                                                            if (atrAlterar < 1 || atrAlterar > 3) {
                                                                                System.out.println("\nOPÇÃO INVALIDA");
                                                                            } else {
                                                                                String novoValor = gui.pegarNovoValorAtributo();
                                                                                String coluna;

                                                                                if (atrAlterar == 1) {
                                                                                    alunoAlterar.setNome(novoValor);
                                                                                    coluna = "NOME";
                                                                                } else if (atrAlterar == 2) {
                                                                                    alunoAlterar.setTelefone(novoValor);
                                                                                    coluna = "TELEFONE";
                                                                                } else {
                                                                                    alunoAlterar.setEmail(novoValor);
                                                                                    coluna = "EMAIL";
                                                                                }

                                                                                if (alunoDAO.alterarAluno(alunoAlterar, coluna)) {
                                                                                    System.out.println("\nALUNO ALTERADO COM SUCESSO");
                                                                                } else {
                                                                                    System.out.println("\nNÃO FOI POSSÍVEL ALTERAR O ALUNO");
                                                                                }
                                                                            }
                                                                        } else {
                                                                            System.out.println("\nID DE ALUNO INVÁLIDO");
                                                                        }
                                                                    } else {
                                                                        System.out.println("\nNENHUM ALUNO CADASTRADO NA SUA ESCOLA");
                                                                    }
                                                                    break;
                                                                //EXCLUIR ALUNO
                                                                case 4:
                                                                    alunos = alunoDAO.listarAlunos(escolaUser);

                                                                    if (!alunos.isEmpty()) {
                                                                        System.out.println("\nLISTA DE ALUNOS: ");
                                                                        for (Aluno a : alunos) {
                                                                            System.out.println(a);
                                                                        }

                                                                        long idAlunoExcluir = gui.escolherAluno();
                                                                        Aluno alunoExcluir = alunoDAO.filtrarAlunos(idAlunoExcluir, escolaUser);

                                                                        if (alunoExcluir != null) {
                                                                            System.out.println("\nALUNO ESCOLHIDO: \n" + alunoExcluir);

                                                                            if (alunoDAO.excluirAluno(alunoExcluir)) {
                                                                                System.out.println("\nALUNO EXCLUIDO COM SUCESSO");
                                                                            } else {
                                                                                System.out.println("\nNAO FOI POSSIVEL EXCLUIR O ALUNO");
                                                                            }
                                                                        } else {
                                                                            System.out.println("\nID DE ALUNO INVÁLIDO");
                                                                        }
                                                                    } else {
                                                                        System.out.println("\nNENHUM ALUNO CADASTRADO NA SUA ESCOLA");
                                                                    }
                                                                    break;
                                                                //VOLTAR PARA O MENU ANTERIOR
                                                                case 5:
                                                                    opcCrudAluno = 6;
                                                                    break;
                                                                //ENCERRAR O PROGRAMA
                                                                case 6:
                                                                    System.out.println("\nENCERRANDO PROGRAMA. . .");
                                                                    opcCrudAluno = 6;
                                                                    opcAdmEscola = 8;
                                                                    opcLogin = 2;
                                                                    break;
                                                                default:
                                                                    System.out.println("\nOPÇÃO INVÁLIDA");
                                                            }
                                                        } catch (NumberFormatException e) {
                                                            System.out.println("\nENTRADA INVÁLIDA!");
                                                        } catch (NullPointerException e) {
                                                            System.out.println("\nERRO NA INTERAÇÃO COM O BANCO");
                                                        } catch (DateTimeParseException e) {
                                                            System.out.println("\nDATA DE NASCIMENTO INFORMADA FORA DO PADRÃO PEDIDO");
                                                        }
                                                    }
                                                } else {
                                                    System.out.println("\nUSUÁRIO PRECISA ESTAR VINCULADO A UMA ESCOLA PARA ACESSAR O MENU DE ALUNOS");
                                                }
                                                break;
                                            //CRUD MATRICULAS
                                            case 5:
                                                int opcMatricula = 0;

                                                if (escolaUser != null) {
                                                    //LOOP MATRICULAS
                                                    while (opcMatricula != 6) {
                                                        try {
                                                            opcMatricula = gui.crudMatricula();

                                                            switch (opcMatricula) {
                                                                //CRIAR MATRICULA
                                                                case 1:
                                                                    List<Aluno> alunos = alunoDAO.listarAlunos(escolaUser);

                                                                    if (!alunos.isEmpty()) {
                                                                        System.out.println("\nLISTA DE ALUNOS: ");
                                                                        for (Aluno a : alunos) {
                                                                            System.out.println(a);
                                                                        }

                                                                        long idAlunoEscolhido = gui.escolherAluno();
                                                                        Aluno alunoEscolhido = alunoDAO.filtrarAlunos(idAlunoEscolhido, escolaUser);

                                                                        if (alunoEscolhido != null) {
                                                                            System.out.println("\nALUNO ESCOLHIDO: \n" + alunoEscolhido);

                                                                            if (!matriculaDAO.verificarMatriculaExistente(alunoEscolhido)) {
                                                                                List<Turma> turmas = turmaDAO.listarTurmas(escolaUser);

                                                                                if (!turmas.isEmpty()) {
                                                                                    System.out.println("\nLISTA DE TURMAS: ");
                                                                                    for (Turma t : turmas) {
                                                                                        System.out.println(t);
                                                                                    }

                                                                                    long idTurmaEscolhida = gui.escolherTurma();
                                                                                    Turma turmaEscolhida = turmaDAO.buscarTurma(idTurmaEscolhida, escolaUser);

                                                                                    if (turmaEscolhida != null) {
                                                                                        System.out.println("\nTURMA ESCOLHIDA: \n" + turmaEscolhida);
                                                                                        Matricula matricula = new Matricula(alunoEscolhido, turmaEscolhida, LocalDateTime.now());

                                                                                        if (matriculaDAO.adicionarMatricula(matricula)) {
                                                                                            System.out.println("\nMATRICULA CADASTRADA COM SUCESSO");
                                                                                        } else {
                                                                                            System.out.println("\nNÃO FOI POSSÍVEL CADASTRAR MATRICULA");
                                                                                        }
                                                                                    } else {
                                                                                        System.out.println("\nID DE TURMA INVÁLIDO");
                                                                                    }
                                                                                } else {
                                                                                    System.out.println("\nNENHUMA TURMA CADASTRADA NA SUA ESCOLA");
                                                                                }
                                                                            } else {
                                                                                System.out.println("\nALUNO JA ESTA MATRICULADO EM UM CURSO");
                                                                            }
                                                                        } else {
                                                                            System.out.println("\nID DE ALUNO INVÁLIDO");
                                                                        }
                                                                    } else {
                                                                        System.out.println("\nNENHUM ALUNO CADASTRADO NA SUA ESCOLA");
                                                                    }
                                                                    break;
                                                                //MOSTRAR MATRICULAS
                                                                case 2:
                                                                    List<Matricula> matriculas = matriculaDAO.listarMatriculas(escolaUser);

                                                                    if (!matriculas.isEmpty()) {
                                                                        System.out.println("\nLISTA DE MATRÍCULAS: ");
                                                                        for (Matricula m : matriculas) {
                                                                            System.out.println(m);
                                                                        }
                                                                    } else {
                                                                        System.out.println("\nNENHUMA MATRICULA CADASTRADA NA SUA ESCOLA");
                                                                    }
                                                                    break;
                                                                //ALTERAR MATRICULA
                                                                case 3:
                                                                    matriculas = matriculaDAO.listarMatriculas(escolaUser);

                                                                    if (!matriculas.isEmpty()) {
                                                                        int modoAlterar = gui.escolherModoAlterar();

                                                                        if (modoAlterar < 1 || modoAlterar > 2) {
                                                                            System.out.println("\nOPÇÃO INVALIDA");
                                                                        } else if (modoAlterar == 1) {
                                                                            System.out.println("\nLISTA DE MATRÍCULAS: ");
                                                                            for (Matricula m : matriculas) {
                                                                                System.out.println(m);
                                                                            }

                                                                            long idMatAlterar = gui.escolherMatricula();
                                                                            Matricula matriculaAlterar = matriculaDAO.buscarMatricula(idMatAlterar, escolaUser);

                                                                            if (matriculaAlterar != null) {
                                                                                System.out.println("\nTURMA DO ALUNO ESCOLHIDO: \n" + matriculaAlterar.getTurma());

                                                                                List<Turma> turmas = turmaDAO.listarTurmas(escolaUser);
                                                                                if (!turmas.isEmpty()) {
                                                                                    System.out.println("\nLISTA DE TURMAS: ");
                                                                                    for (Turma t : turmas) {
                                                                                        System.out.println(t);
                                                                                    }

                                                                                    long idTurmaDestino = gui.escolherTurmaDestino();
                                                                                    Turma turmaDestino = turmaDAO.buscarTurma(idTurmaDestino, escolaUser);

                                                                                    if (turmaDestino != null) {
                                                                                        matriculaAlterar.setTurma(turmaDestino);
                                                                                        String coluna = "IDTURMA";

                                                                                        if (matriculaDAO.alterarMatriculaAlunoPorAluno(matriculaAlterar, coluna)) {
                                                                                            System.out.println("\nTURMA DO ALUNO ALTERADA COM SUCESSO");
                                                                                            boolean mudarPeriodo = gui.querMudarPeriodo(matriculaAlterar.getTurma());

                                                                                            if (mudarPeriodo) {
                                                                                                if (turmaDAO.alterarPeriodoTurma(matriculaAlterar.getTurma())) {
                                                                                                    System.out.println("\nPERÍODO ALTERADO COM SUCESSO");
                                                                                                } else {
                                                                                                    System.out.println("\nNÃO FOI POSSÍVEL ALTERAR PERÍODO DA TURMA");
                                                                                                }
                                                                                            }

                                                                                            System.out.println("\nMATRÍCULA ALTERADA COM SUCESSO");
                                                                                        }
                                                                                    } else {
                                                                                        System.out.println("\nID DE TURMA INVÁLIDO");
                                                                                    }
                                                                                } else {
                                                                                    System.out.println("\nNENHUMA TURMA CADASTARDA NA SUA ESCOLA");
                                                                                }
                                                                            } else {
                                                                                System.out.println("\nID DE MATRÍCULA INVÁLIDO");
                                                                            }
                                                                        } else {
                                                                            List<Turma> turmas = turmaDAO.listarTurmas(escolaUser);

                                                                            if (!turmas.isEmpty()) {
                                                                                System.out.println("\nLISTA DE TURMAS: ");
                                                                                for (Turma t : turmas) {
                                                                                    System.out.println(t);
                                                                                }

                                                                                long idTurmaAlvo = gui.escolherTurma();
                                                                                Turma turmaAlvo = turmaDAO.buscarTurma(idTurmaAlvo, escolaUser);
                                                                                System.out.println("\nTURMA ESCOLHIDA: \n" + turmaAlvo);

                                                                                if (turmaAlvo != null) {
                                                                                    System.out.println("\nLISTA DE TURMAS: ");
                                                                                    for (Turma t : turmas) {
                                                                                        System.out.println(t);
                                                                                    }

                                                                                    long idTurmaADestino = gui.escolherTurma();
                                                                                    Turma turmaDestino = turmaDAO.buscarTurma(idTurmaADestino, escolaUser);
                                                                                    System.out.println("\nTURMA ESCOLHIDA: \n" + turmaDestino);

                                                                                    if (turmaDestino != null) {
                                                                                        String coluna = "IDTURMA";
                                                                                        if (matriculaDAO.alterarMatriculaTurmaInteira(turmaAlvo, turmaDestino, coluna)) {
                                                                                            turmaDAO.alterarPeriodoTurma(turmaDestino);
                                                                                            System.out.println("\nALUNOS TRANSFERIDOS COM SUCESSO");
                                                                                        } else {
                                                                                            System.out.println("\nNÃO FOI POSSÍVEL MUDAR TURMAS");
                                                                                        }
                                                                                    } else {
                                                                                        System.out.println("\nID DE TURMA INVÁLIDO");
                                                                                    }
                                                                                } else {
                                                                                    System.out.println("\nID DE TURMA INVÁLIDO");
                                                                                }
                                                                            } else {
                                                                                System.out.println("\nNENHUMA TURMA CADASTRADA NA SUA ESCOLA");
                                                                            }
                                                                        }
                                                                    } else {
                                                                        System.out.println("\nNENHUMA MATRÍCULA CADASTRADA NA SUA ESCOLA");
                                                                    }
                                                                    break;
                                                                //EXCLUIR MATRICULA
                                                                case 4:
                                                                    matriculas = matriculaDAO.listarMatriculas(escolaUser);
                                                                    if (!matriculas.isEmpty()) {
                                                                        System.out.println("\nLISTA DE MATRÍCULAS: ");
                                                                        for (Matricula m : matriculas) {
                                                                            System.out.println(m);
                                                                        }

                                                                        long idMatriculaExcluir = gui.escolherMatricula();
                                                                        Matricula matriculaExcluir = matriculaDAO.filtrarMatriculas(idMatriculaExcluir, escolaUser);

                                                                        if (matriculaExcluir != null) {
                                                                            System.out.println("\nMATRÍCULA ESCOLHIDA: \n" + matriculaExcluir);

                                                                            if (matriculaDAO.excluirMatricula(matriculaExcluir)) {
                                                                                System.out.println("\nMATRÍCULA EXCLUIDA COM SUCESSO");
                                                                            } else {
                                                                                System.out.println("\nERRO AO EXCLUIR MATRÍCULA");
                                                                            }
                                                                        } else {
                                                                            System.out.println("\nID DE MATRÍCULA INVÁLIDO");
                                                                        }
                                                                    } else {
                                                                        System.out.println("\nNENHUMA MATRÍCULA CADASTRADA NA SUA ESCOLA");
                                                                    }
                                                                    break;
                                                                //VOLTAR PARA O MENU ANTERIOR
                                                                case 5:
                                                                    opcMatricula = 6;
                                                                    break;
                                                                //ENCERRAR O PROGRAMA
                                                                case 6:
                                                                    System.out.println("\nENCERRANDO PROGRAMA. . .");
                                                                    opcMatricula = 6;
                                                                    opcAdmEscola = 8;
                                                                    opcLogin = 2;
                                                                    break;
                                                                default:
                                                                    System.out.println("\nOPÇÃO INVÁLIDA");
                                                            }
                                                        } catch (NumberFormatException e) {
                                                            System.out.println("\nENTRADA INVÁLIDA!");
                                                        } catch (NullPointerException e) {
                                                            System.out.println("\nERRO NA INTERAÇÃO COM O BANCO");
                                                        }
                                                    }
                                                } else {
                                                    System.out.println("\nUSUÁRIO PRECISA ESTAR VINCULADO A UMA ESCOLA PARA ACESSAR O MENU DE MATRICULAS");
                                                }
                                                break;
                                            //CRUD VINCULO USUARIOS ESCOLA
                                            case 6:
                                                int opcVinculoUser = 0;

                                                if (escolaUser != null) {
                                                    while (opcVinculoUser != 5) {
                                                        try {
                                                            opcVinculoUser = gui.vincularFuncionarioEscola();

                                                            switch (opcVinculoUser) {
                                                                //VINCULAR USUARIO A UMA ESCOLA
                                                                case 1:
                                                                    List<Usuario> usuarios = usuarioDAO.listarUsuarios(escolaUser);

                                                                    if (!usuarios.isEmpty()) {
                                                                        System.out.println("\nLISTA DE USUÁRIOS: ");
                                                                        for (Usuario u : usuarios) {
                                                                            System.out.println(u);
                                                                        }

                                                                        long idUserAlterarVinculo = gui.escolherUsuario();
                                                                        Usuario usuarioAlterarVinculo = usuarioDAO.buscarUsuario(idUserAlterarVinculo, escolaUser);

                                                                        if (usuarioAlterarVinculo != null) {
                                                                            System.out.println("\nUSUÁRIO ESCOLHIDO: \n" + usuarioAlterarVinculo);

                                                                            if (usuarioAlterarVinculo.getEscola() == null) {
                                                                                usuarioAlterarVinculo.setEscola(escolaUser);
                                                                                String coluna = "IDESCOLA";

                                                                                if (usuarioDAO.alterarUsuario(usuarioAlterarVinculo, coluna)) {
                                                                                    System.out.println("\nESCOLA DO USUÁRIO ALTERADA COM SUCESSO");
                                                                                } else {
                                                                                    System.out.println("\nNÃO FOI POSSÍVEL MUDAR ESCOLA DO USUÁRIO");
                                                                                }
                                                                            } else {
                                                                                System.out.println("\nO USUÁRIO JA ESTA VINCULADO A SUA ESCOLA");
                                                                            }
                                                                        } else {
                                                                            System.out.println("\nID DE USUÁRIO INVÁLIDO");
                                                                        }
                                                                    } else {
                                                                        System.out.println("\nNENHUM USUÁRIO CADASTRADO NA SUA ESCOLA");
                                                                    }
                                                                    break;
                                                                //REMOVER USUARIO DE UMA ESCOLA
                                                                case 2:
                                                                    usuarios = usuarioDAO.listarUsuarios(escolaUser);

                                                                    if (!usuarios.isEmpty()) {
                                                                        System.out.println("\nLISTA DE USUÁRIOS: ");
                                                                        for (Usuario u : usuarios) {
                                                                            System.out.println(u);
                                                                        }

                                                                        long idUsuarioExcluirVinculo = gui.escolherUsuario();
                                                                        Usuario usuarioExcluirVinculo = usuarioDAO.buscarUsuario(idUsuarioExcluirVinculo, escolaUser);

                                                                        if (usuarioExcluirVinculo != null) {
                                                                            System.out.println("\nUSUARIO ESCOLHIDO: \n" + usuarioExcluirVinculo);
                                                                            String coluna = "IDESCOLA";
                                                                            usuarioExcluirVinculo.setEscola(null);

                                                                            if (usuarioDAO.alterarUsuario(usuarioExcluirVinculo, coluna)) {
                                                                                System.out.println("\nESCOLA DO USUÁRIO REMOVIDA COM SUCESSO");
                                                                            } else {
                                                                                System.out.println("\nNÃO FOI POSSIVEL REMOVER ESCOLA DO USUARIO");
                                                                            }
                                                                        } else {
                                                                            System.out.println("\nID DE USUÁRIO INVÁLIDO");
                                                                        }
                                                                    } else {
                                                                        System.out.println("\nNENHUM USUÁRIO CADASTRADO NA SUA ESCOLA");
                                                                    }
                                                                    break;
                                                                //MOSTRAR USUARIOS
                                                                case 3:
                                                                    usuarios = usuarioDAO.listarUsuarios(escolaUser);

                                                                    if (!usuarios.isEmpty()) {
                                                                        System.out.println("\nLISTA DE USUÁRIOS: ");
                                                                        for (Usuario u : usuarios) {
                                                                            System.out.println(u);
                                                                        }
                                                                    } else {
                                                                        System.out.println("\nNENHUM USUÁRIO CADASTRADO NA SUA ESCOLA");
                                                                    }
                                                                    break;
                                                                //VOLTAR PARA O MENU ANTERIOR
                                                                case 4:
                                                                    opcVinculoUser = 5;
                                                                    break;
                                                                //ENCERRAR O PROGRAMA
                                                                case 5:
                                                                    System.out.println("\nENCERRANDO PROGRAMA. . .");
                                                                    opcVinculoUser = 5;
                                                                    opcAdmEscola = 8;
                                                                    opcLogin = 2;
                                                                    break;
                                                                default:
                                                                    System.out.println("\nOPÇÃO INVÁLIDA");
                                                            }
                                                        } catch (NumberFormatException e) {
                                                            System.out.println("\nENTRADA INVÁLIDA!");
                                                        } catch (NullPointerException e) {
                                                            System.out.println("\nERRO NA INTERAÇÃO COM O BANCO");
                                                        }
                                                    }
                                                } else {
                                                    System.out.println("\nUSUÁRIO PRECISA ESTAR VINCULADO A UMA ESCOLA PARA ACESSAR O MENU DE VINCULO DOS FUNCIONARIOS");
                                                }
                                                break;
                                            //VOLTAR PARA O MENU ANTERIOR
                                            case 7:
                                                opcAdmEscola = 8;
                                                break;
                                            //ENCERRAR O PROGRAMA
                                            case 8:
                                                System.out.println("\nENCERRANDO PROGRAMA. . .");
                                                opcAdmEscola = 8;
                                                opcLogin = 2;
                                                break;
                                            default:
                                                System.out.println("\nOPÇÃO INVÁLIDA");
                                        }
                                    } catch (NumberFormatException e) {
                                        System.out.println("\nENTRADA INVÁLIDA!");
                                    }
                                }
                                //VERIRICA O TIPO DE USUARIO QUE FOI LOGADO
                            } else {
                                int opcFuncionario = 0;

                                if (escolaUser != null) {
                                    while (opcFuncionario != 4) {
                                        try {
                                            opcFuncionario = gui.menuFuncionario();

                                            switch (opcFuncionario) {
                                                //CRUD ALUNOS
                                                case 1:
                                                    int opcCrudAluno = 0;
                                                    //LOOP ALUNOS
                                                    while (opcCrudAluno != 6) {
                                                        try {
                                                            opcCrudAluno = gui.crudAluno();

                                                            switch (opcCrudAluno) {
                                                                //CRIAR ALUNO
                                                                case 1:
                                                                    int modoCriarAluno = gui.modoCriarAluno();

                                                                    if (modoCriarAluno < 1 || modoCriarAluno > 2) {
                                                                        System.out.println("\nOPÇÃO INVÁLIDA");
                                                                    } else if (modoCriarAluno == 1) {
                                                                        Aluno aluno = gui.criarAluno();

                                                                        if (alunoDAO.adicionarAluno(aluno)) {
                                                                            System.out.println("\nALUNO CADASTRADO COM SUCESSO");
                                                                        } else {
                                                                            System.out.println("\nNÃO FOI POSSÍVEL CADASTRAR ALUNO");
                                                                        }
                                                                    } else {
                                                                        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                                                                        Path pathDir = Paths.get("./ImportacaoAlunos");
                                                                        Path pathArq = Paths.get("./ImportacaoAlunos/alunos.txt");

                                                                        try {
                                                                            if (!Files.exists(pathDir)) {
                                                                                Files.createDirectory(pathDir);
                                                                            }

                                                                            if (!Files.exists(pathArq)) {
                                                                                Files.createFile(pathArq);
                                                                            }

                                                                            if (gui.importacaoAluno()) {
                                                                                List<String> linhas = Files.readAllLines(pathArq);

                                                                                for (String linha : linhas) {
                                                                                    String infoAluno[] = linha.split(" \\| ");

                                                                                    String nome = infoAluno[0];
                                                                                    String cpf = infoAluno[1];
                                                                                    LocalDate nascimento = LocalDate.parse(infoAluno[2], dtf);
                                                                                    String telefone = infoAluno[3];
                                                                                    String email = infoAluno[4];

                                                                                    Aluno a = new Aluno(nome, cpf, nascimento, telefone, email, LocalDateTime.now());

                                                                                    if (alunoDAO.adicionarAluno(a)) {
                                                                                        System.out.println("\nALUNO CADASTRADO COM SUCESSO");
                                                                                    } else {
                                                                                        System.out.println("\nNÃO FOI POSSÍVEL CADASTRAR ALUNO");
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                System.out.println("\nIMPORTAÇÃO DE ALUNO NÃO FOI CONCLUIDA");
                                                                            }
                                                                        } catch (IOException e) {
                                                                            System.out.println("ERRO NA INTERAÇÃO COM O ARQUIVO ALUNO.TXT");
                                                                        }
                                                                    }
                                                                    break;
                                                                //MOSTRAR ALUNOS
                                                                case 2:
                                                                    List<Aluno> alunos = alunoDAO.listarAlunos(escolaUser);

                                                                    if (!alunos.isEmpty()) {
                                                                        System.out.println("\nLISTA DE ALUNOS: ");
                                                                        for (Aluno a : alunos) {
                                                                            System.out.println(a);
                                                                        }
                                                                    } else {
                                                                        System.out.println("\nNENHUM ALUNO CADASTRADO NA SUA ESCOLA");
                                                                    }
                                                                    break;
                                                                //ALTERAR ALUNO
                                                                case 3:
                                                                    alunos = alunoDAO.listarAlunos(escolaUser);

                                                                    if (!alunos.isEmpty()) {
                                                                        System.out.println("\nLISTA DE ALUNOS: ");
                                                                        for (Aluno a : alunos) {
                                                                            System.out.println(a);
                                                                        }

                                                                        long idAlunoAlterar = gui.escolherAluno();
                                                                        Aluno alunoAlterar = alunoDAO.filtrarAlunos(idAlunoAlterar, escolaUser);

                                                                        if (alunoAlterar != null) {
                                                                            System.out.println("\nALUNO ESCOLHIDO: \n" + alunoAlterar);
                                                                            int atrAlterar = gui.escolherAtributoAluno();

                                                                            if (atrAlterar < 1 || atrAlterar > 3) {
                                                                                System.out.println("\nOPÇÃO INVALIDA");
                                                                            } else {
                                                                                String novoValor = gui.pegarNovoValorAtributo();
                                                                                String coluna;

                                                                                if (atrAlterar == 1) {
                                                                                    alunoAlterar.setNome(novoValor);
                                                                                    coluna = "NOME";
                                                                                } else if (atrAlterar == 2) {
                                                                                    alunoAlterar.setTelefone(novoValor);
                                                                                    coluna = "TELEFONE";
                                                                                } else {
                                                                                    alunoAlterar.setEmail(novoValor);
                                                                                    coluna = "EMAIL";
                                                                                }

                                                                                if (alunoDAO.alterarAluno(alunoAlterar, coluna)) {
                                                                                    System.out.println("\nALUNO ALTERADO COM SUCESSO");
                                                                                } else {
                                                                                    System.out.println("\nNÃO FOI POSSÍVEL ALTERAR O ALUNO");
                                                                                }
                                                                            }
                                                                        } else {
                                                                            System.out.println("\nID DE ALUNO INVÁLIDO");
                                                                        }
                                                                    } else {
                                                                        System.out.println("\nNENHUM ALUNO CADASTRADO NA SUA ESCOLA");
                                                                    }
                                                                    break;
                                                                //EXCLUIR ALUNO
                                                                case 4:
                                                                    alunos = alunoDAO.listarAlunos(escolaUser);

                                                                    if (!alunos.isEmpty()) {
                                                                        System.out.println("\nLISTA DE ALUNOS: ");
                                                                        for (Aluno a : alunos) {
                                                                            System.out.println(a);
                                                                        }

                                                                        long idAlunoExcluir = gui.escolherAluno();
                                                                        Aluno alunoExcluir = alunoDAO.filtrarAlunos(idAlunoExcluir, escolaUser);

                                                                        if (alunoExcluir != null) {
                                                                            System.out.println("\nALUNO ESCOLHIDO: \n" + alunoExcluir);

                                                                            if (alunoDAO.excluirAluno(alunoExcluir)) {
                                                                                System.out.println("\nALUNO EXCLUIDO COM SUCESSO");
                                                                            } else {
                                                                                System.out.println("\nNAO FOI POSSIVEL EXCLUIR O ALUNO");
                                                                            }
                                                                        } else {
                                                                            System.out.println("\nID DE ALUNO INVÁLIDO");
                                                                        }
                                                                    } else {
                                                                        System.out.println("\nNENHUM ALUNO CADASTRADO NA SUA ESCOLA");
                                                                    }
                                                                    break;
                                                                //VOLTAR PARA O MENU ANTERIOR
                                                                case 5:
                                                                    opcCrudAluno = 6;
                                                                    break;
                                                                //ENCERRAR O PROGRAMA
                                                                case 6:
                                                                    System.out.println("\nENCERRANDO PROGRAMA. . .");
                                                                    opcCrudAluno = 6;
                                                                    opcFuncionario = 4;
                                                                    opcLogin = 2;
                                                                    break;
                                                                default:
                                                                    System.out.println("\nOPÇÃO INVÁLIDA");
                                                            }
                                                        } catch (NumberFormatException e) {
                                                            System.out.println("\nENTRADA INVÁLIDA!");
                                                        } catch (NullPointerException e) {
                                                            System.out.println("\nERRO NA INTERAÇÃO COM O BANCO");
                                                        } catch (DateTimeParseException e) {
                                                            System.out.println("\nDATA DE NASCIMENTO INFORMADA FORA DO PADRÃO PEDIDO");
                                                        }
                                                    }
                                                    break;
                                                //RELATORIOS
                                                case 2:
                                                    int opcRelatorios = 0;
                                                    //LOOP RELATORIOS
                                                    while (opcRelatorios != 5) {
                                                        try {
                                                            DateTimeFormatter df = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                                                            opcRelatorios = gui.menuRelatorios();
                                                            switch (opcRelatorios) {
                                                                //REGISTRO PROFESSOR
                                                                case 1:
                                                                    int opcRegistroProf = 0;

                                                                    while (opcRegistroProf != 7) {
                                                                        try {
                                                                            opcRegistroProf = gui.menuRegistroProf();

                                                                            switch (opcRegistroProf) {
                                                                                //CRIAR REGISTRO
                                                                                case 1:
                                                                                    List<Turma> turmas = turmaDAO.listarTurmas(escolaUser);

                                                                                    if (!turmas.isEmpty()) {
                                                                                        System.out.println("\nLISTA DE TURMAS: ");
                                                                                        for (Turma t : turmas) {
                                                                                            System.out.println(t);
                                                                                        }

                                                                                        long idTurma = gui.escolherTurma();
                                                                                        Turma turma = turmaDAO.buscarTurma(idTurma, escolaUser);

                                                                                        if (turma != null) {
                                                                                            System.out.println("\nTURMA ESCOLHIDA: \n" + turma);
                                                                                            RegistroProfessor rp = gui.criarRegistroTurma(Util.getUsuarioLogado(), turma);

                                                                                            if (registroProfDAO.adicionarRegistroProfessor(rp)) {
                                                                                                System.out.println("\nANOTAÇÃO REGISTRADA COM SUCESSO");
                                                                                            } else {
                                                                                                System.out.println("\nNÃO FOI POSSÍVEL REGISTRAR SUA ANOTAÇÃO");
                                                                                            }
                                                                                        } else {
                                                                                            System.out.println("\nID DE TURMA INVÁLIDO");
                                                                                        }
                                                                                    } else {
                                                                                        System.out.println("\nNENHUMA TURMA CADASTRADA NA SUA ESCOLA");
                                                                                    }
                                                                                    break;
                                                                                //MOSTRAR REGISTROS
                                                                                case 2:
                                                                                    List<RegistroProfessor> registrosProfessor = registroProfDAO.listarRegistroProfessor(Util.getUsuarioLogado());

                                                                                    if (!registrosProfessor.isEmpty()) {
                                                                                        System.out.println("\nLISTA DOS REGISTROS DE TURMAS: ");
                                                                                        for (RegistroProfessor rp : registrosProfessor) {
                                                                                            System.out.println(rp);
                                                                                        }
                                                                                    } else {
                                                                                        System.out.println("\nNENHUM REGISTRO FEITO POR VOCE FOI ENCONTRADO");
                                                                                    }
                                                                                    break;
                                                                                //ALTERAR REGISTRO
                                                                                case 3:
                                                                                    registrosProfessor = registroProfDAO.listarRegistroProfessor(Util.getUsuarioLogado());

                                                                                    if (!registrosProfessor.isEmpty()) {
                                                                                        System.out.println("\nLISTA DOS REGISTROS DE TURMAS: ");
                                                                                        for (RegistroProfessor rp : registrosProfessor) {
                                                                                            System.out.println(rp);
                                                                                        }

                                                                                        long idRegistroAlterar = gui.escolherRegistro();
                                                                                        RegistroProfessor rp = registroProfDAO.buscarRegistroProfessor(idRegistroAlterar, Util.getUsuarioLogado());

                                                                                        if (rp != null) {
                                                                                            System.out.println("\nREGISTRO ESCOLHIDO: \n" + rp);
                                                                                            int atrAlterar = gui.escolherAtributoRegistro();

                                                                                            if (atrAlterar < 1 || atrAlterar > 3) {
                                                                                                System.out.println("\nOPÇÃO INVÁLIDA");
                                                                                            } else {
                                                                                                String novoValor = gui.pegarNovoValorAtributo();
                                                                                                String coluna;

                                                                                                if (atrAlterar == 1) {
                                                                                                    rp.setPeriodo(novoValor);
                                                                                                    coluna = "PERIODO";
                                                                                                } else if (atrAlterar == 2) {
                                                                                                    rp.setDisciplina(novoValor);
                                                                                                    coluna = "DISCIPLINA";
                                                                                                } else {
                                                                                                    rp.setRevisaoGeral(novoValor);
                                                                                                    coluna = "REVISAOGERAL";
                                                                                                }

                                                                                                if (registroProfDAO.alterarRegistroProfessor(rp, coluna)) {
                                                                                                    System.out.println("\nREGISTRO ALTERADO COM SUCESSO");
                                                                                                } else {
                                                                                                    System.out.println("\nNÃO FOI POSSÍVEL ALTERAR O REGISTRO");
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            System.out.println("\nID DE REGISTRO INVÁLIDO");
                                                                                        }
                                                                                    } else {
                                                                                        System.out.println("\nNENHUM REGISTRO FEITO POR VOCE FOI ENCONTRADO");
                                                                                    }
                                                                                    break;
                                                                                //DELETAR REGISTRO
                                                                                case 4:
                                                                                    registrosProfessor = registroProfDAO.listarRegistroProfessor(Util.getUsuarioLogado());

                                                                                    if (!registrosProfessor.isEmpty()) {
                                                                                        System.out.println("\nLISTA DOS REGISTROS DE TURMAS: ");
                                                                                        for (RegistroProfessor rp : registrosProfessor) {
                                                                                            System.out.println(rp);
                                                                                        }

                                                                                        long idRegistroExcluir = gui.escolherRegistro();
                                                                                        RegistroProfessor rp = registroProfDAO.buscarRegistroProfessor(idRegistroExcluir, Util.getUsuarioLogado());

                                                                                        if (rp != null) {
                                                                                            System.out.println("\nREGISTRO ESCOLHIDO: \n" + rp);

                                                                                            if (registroProfDAO.excluirRegistroProfessor(rp)) {
                                                                                                System.out.println("\nREGISTRO EXCLUIDO COM SUCESSO");
                                                                                            } else {
                                                                                                System.out.println("\nNÃO FOI POSSÍVEL EXCLUIR O REGISTRO");
                                                                                            }
                                                                                        } else {
                                                                                            System.out.println("\nID DE REGISTRO INVÁLIDO");
                                                                                        }
                                                                                    } else {
                                                                                        System.out.println("\nNENHUM REGISTRO FEITO POR VOCE FOI ENCONTRADO");
                                                                                    }
                                                                                    break;
                                                                                //GERAR RELATORIO TURMA
                                                                                case 5:
                                                                                    turmas = turmaDAO.listarTurmas(escolaUser);

                                                                                    if (!turmas.isEmpty()) {
                                                                                        System.out.println("\nLISTA DE TURMAS: ");
                                                                                        for (Turma t : turmas) {
                                                                                            System.out.println(t);
                                                                                        }

                                                                                        long id = gui.escolherTurma();
                                                                                        Turma turma = turmaDAO.buscarTurma(id, escolaUser);

                                                                                        if (turma != null) {
                                                                                            System.out.println("\nTURMA ESCOLHIDA: \n" + turma);
                                                                                            registrosProfessor = registroProfDAO.relatorioRegistroProfessor(turma, Util.getUsuarioLogado());

                                                                                            if (!registrosProfessor.isEmpty()) {
                                                                                                Path pathDir = Paths.get("./Relatorios/" + turma.getEscola().getNome() + "/RelatoriosDeTurma/" + turma.getNome());
                                                                                                String pathArq = pathDir + "/" + turma.getNome() + ".pdf";

                                                                                                try {
                                                                                                    if (!Files.exists(pathDir)) {
                                                                                                        Files.createDirectories(pathDir);
                                                                                                    }

                                                                                                    Document document = new Document();
                                                                                                    PdfWriter.getInstance(document, new FileOutputStream(pathArq));

                                                                                                    document.open();
                                                                                                    Paragraph p = new Paragraph(registrosProfessor.get(0).getTurma().getNome() + " - " + registrosProfessor.get(0).getTurma().getCurso().getNome() + " - " + registrosProfessor.get(0).getTurma().getPeriodo(), FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18));
                                                                                                    p.setAlignment((Element.ALIGN_CENTER));
                                                                                                    document.add(p);
                                                                                                    document.add(new Paragraph("\n"));

                                                                                                    for (RegistroProfessor rp : registrosProfessor) {
                                                                                                        document.add(new Paragraph(rp.getDtCriacao().format(df).toString()));
                                                                                                        document.add(new Paragraph("Professor: " + rp.getProfessor().getPessoa().getNome()));
                                                                                                        document.add(new Paragraph("Disciplina: " + rp.getDisciplina() + " | Periodo: " + rp.getPeriodo()));
                                                                                                        document.add(new Paragraph("Revisão Geral: " + rp.getRevisaoGeral()));
                                                                                                        document.add(new Paragraph("\n"));
                                                                                                    }

                                                                                                    document.close();

                                                                                                    System.out.println("\nRELATORIO GERADO COM SUCESSO NA PASTA " + pathArq);

                                                                                                } catch (IOException e) {
                                                                                                    System.out.println("ERRO NA CRIACAO DO RELATORIO");
                                                                                                } catch (DocumentException e) {
                                                                                                    System.out.println("ERRO NA CRIACAO DO RELATORIO");
                                                                                                }
                                                                                            } else {
                                                                                                System.out.println("\nNENHUM REGISTRO CADASTRADO PARA ESSA TURMA");
                                                                                            }
                                                                                        } else {
                                                                                            System.out.println("\nID DE TURMA INVÁLIDOA");
                                                                                        }
                                                                                    } else {
                                                                                        System.out.println("\nNENHUMA TURMA CADASTRADA NA SUA ESCOLA");
                                                                                    }
                                                                                    break;
                                                                                //VOLTAR PARA O MENU ANTERIOR
                                                                                case 6:
                                                                                    opcRegistroProf = 7;
                                                                                    break;
                                                                                //ENCERRAR O PROGRAMA
                                                                                case 7:
                                                                                    System.out.println("\nENCERRANDO PROGRAMA. . .");
                                                                                    opcRegistroProf = 7;
                                                                                    opcRelatorios = 5;
                                                                                    opcFuncionario = 4;
                                                                                    opcLogin = 2;
                                                                                    break;
                                                                                default:
                                                                                    System.out.println("\nOPÇÃO INVÁLIDA");
                                                                            }
                                                                        } catch (NumberFormatException e) {
                                                                            System.out.println("\nENTRADA INVÁLIDA!");
                                                                        } catch (NullPointerException e) {
                                                                            System.out.println("\nERRO NA INTERAÇÃO COM O BANCO");
                                                                        }
                                                                    }
                                                                    break;
                                                                //REGISTRO PROFESSOR DESCRICAO
                                                                case 2:
                                                                    int opcRegistroProfDesc = 0;

                                                                    while (opcRegistroProfDesc != 7) {
                                                                        try {
                                                                            opcRegistroProfDesc = gui.menuRegistroProfDesc();

                                                                            switch (opcRegistroProfDesc) {
                                                                                //CRIAR REGISTRO
                                                                                case 1:
                                                                                    List<RegistroProfessor> registrosProfessor = registroProfDAO.listarRegistroProfessor(Util.getUsuarioLogado());

                                                                                    if (!registrosProfessor.isEmpty()) {
                                                                                        System.out.println("\nLISTA DOS REGISTROS DE TURMAS: ");
                                                                                        for (RegistroProfessor rp : registrosProfessor) {
                                                                                            System.out.println(rp);
                                                                                        }

                                                                                        long idRegistro = gui.escolherRegistro();
                                                                                        RegistroProfessor rp = registroProfDAO.buscarRegistroProfessor(idRegistro, Util.getUsuarioLogado());

                                                                                        if (rp != null) {
                                                                                            System.out.println("\nREGISTRO ESCOLHIDO: \n" + rp);
                                                                                            List<Aluno> alunos = alunoDAO.listarAlunosTurma(rp.getTurma());

                                                                                            if (!alunos.isEmpty()) {
                                                                                                System.out.println("\nLISTA DE ALUNOS: ");
                                                                                                for (Aluno a : alunos) {
                                                                                                    System.out.println(a);
                                                                                                }

                                                                                                long idAluno = gui.escolherAluno();
                                                                                                Aluno aluno = alunoDAO.buscarAlunosTurma(idAluno, rp.getTurma());

                                                                                                if (aluno != null) {
                                                                                                    System.out.println("\nALUNO ESCOLHIDO: \n" + aluno);
                                                                                                    RegistroProfessorDescricao rpd = gui.criarRegistroAluno(rp, aluno);

                                                                                                    if (registroProfDescDAO.adicionarRegistroProfessorDescricao(rpd)) {
                                                                                                        System.out.println("\nREGISTRO SOBRE ALUNO CADASTRADO COM SUCESSO");
                                                                                                    } else {
                                                                                                        System.out.println("\nNÃO FOI POSSÍVEL ADICIONAR REGISTRO SOBRE ALUNO");
                                                                                                    }
                                                                                                } else {
                                                                                                    System.out.println("\nID DE ALUNO INVÁLIDO");
                                                                                                }
                                                                                            } else {
                                                                                                System.out.println("\nNENHUM ALUNO CADASTRO NA TURMA DESSE REGISTRO");
                                                                                            }
                                                                                        } else {
                                                                                            System.out.println("\nID DE REGISTO INVÁLIDO");
                                                                                        }
                                                                                    } else {
                                                                                        System.out.println("\nNENHUM REGISTRO DE TURMA CADASTRADO POR VOCE");
                                                                                    }
                                                                                    break;
                                                                                //MOSTRAR REGISTROS DESCRICAO
                                                                                case 2:
                                                                                    registrosProfessor = registroProfDAO.listarRegistroProfessor(Util.getUsuarioLogado());

                                                                                    if (!registrosProfessor.isEmpty()) {
                                                                                        System.out.println("\nLISTA DOS REGISTROS DE TURMAS: ");
                                                                                        for (RegistroProfessor rp : registrosProfessor) {
                                                                                            System.out.println(rp);
                                                                                        }

                                                                                        long idRegistro = gui.escolherRegistro();
                                                                                        RegistroProfessor rp = registroProfDAO.buscarRegistroProfessor(idRegistro, Util.getUsuarioLogado());

                                                                                        if (rp != null) {
                                                                                            System.out.println("\nREGISTRO ESCOLHIDO: \n" + rp);
                                                                                            List<Aluno> alunos = alunoDAO.listarAlunosTurma(rp.getTurma());

                                                                                            if (!alunos.isEmpty()) {
                                                                                                System.out.println("\nLISTA DE ALUNOS: ");
                                                                                                for (Aluno a : alunos) {
                                                                                                    System.out.println(a);
                                                                                                }

                                                                                                long idAluno = gui.escolherAluno();
                                                                                                Aluno aluno = alunoDAO.buscarAlunosTurma(idAluno, rp.getTurma());

                                                                                                if (aluno != null) {
                                                                                                    System.out.println("\nALUNO ESCOLHIDO: \n" + aluno);
                                                                                                    List<RegistroProfessorDescricao> registrosProfessorDescricao = registroProfDescDAO.listarRegistroProfessorDescricao(aluno, Util.getUsuarioLogado());

                                                                                                    if (!registrosProfessorDescricao.isEmpty()) {
                                                                                                        for (RegistroProfessorDescricao rpd : registrosProfessorDescricao) {
                                                                                                            System.out.println(rpd);
                                                                                                        }
                                                                                                    } else {
                                                                                                        System.out.println("\nALUNO ESCOLHIDO NAO TEM DESCRIOÇÕES PARA ESSE REGISTRO");
                                                                                                    }
                                                                                                } else {
                                                                                                    System.out.println("\nID DE ALUNO INVÁLIDO");
                                                                                                }
                                                                                            } else {
                                                                                                System.out.println("\nNENHUM ALUNO CADASTRO NA TURMA DESSE REGISTRO");
                                                                                            }
                                                                                        } else {
                                                                                            System.out.println("\nID DE REGISTO INVÁLIDO");
                                                                                        }
                                                                                    } else {
                                                                                        System.out.println("\nNENHUM REGISTRO DE TURMA CADASTRADO POR VOCE");
                                                                                    }
                                                                                    break;
                                                                                //ALTERAR REGISTRO
                                                                                case 3:
                                                                                    registrosProfessor = registroProfDAO.listarRegistroProfessor(Util.getUsuarioLogado());

                                                                                    if (!registrosProfessor.isEmpty()) {
                                                                                        System.out.println("\nLISTA DOS REGISTROS DE TURMAS: ");
                                                                                        for (RegistroProfessor rp : registrosProfessor) {
                                                                                            System.out.println(rp);
                                                                                        }

                                                                                        long idRegistro = gui.escolherRegistro();
                                                                                        RegistroProfessor rp = registroProfDAO.buscarRegistroProfessor(idRegistro, Util.getUsuarioLogado());

                                                                                        if (rp != null) {
                                                                                            System.out.println("\nREGISTRO ESCOLHIDO: \n" + rp);
                                                                                            List<Aluno> alunos = alunoDAO.listarAlunosTurma(rp.getTurma());

                                                                                            if (!alunos.isEmpty()) {
                                                                                                System.out.println("\nLISTA DE ALUNOS: ");
                                                                                                for (Aluno a : alunos) {
                                                                                                    System.out.println(a);
                                                                                                }

                                                                                                long idAluno = gui.escolherAluno();
                                                                                                Aluno aluno = alunoDAO.buscarAlunosTurma(idAluno, rp.getTurma());

                                                                                                if (aluno != null) {
                                                                                                    System.out.println("\nALUNO ESCOLHIDO: \n" + aluno);
                                                                                                    List<RegistroProfessorDescricao> registrosProfessorDescricao = registroProfDescDAO.listarRegistroProfessorDescricao(aluno, Util.getUsuarioLogado());

                                                                                                    if (!registrosProfessorDescricao.isEmpty()) {
                                                                                                        System.out.println("\nLISTA DOS REGISTROS DO ALUNO: ");
                                                                                                        for (RegistroProfessorDescricao rpd : registrosProfessorDescricao) {
                                                                                                            System.out.println(rpd);
                                                                                                        }

                                                                                                        long id = gui.escolherRegistroDesc();
                                                                                                        RegistroProfessorDescricao rpd = registroProfDescDAO.buscarRegistroProfessorDescricao(id, Util.getUsuarioLogado());

                                                                                                        if (rpd != null) {
                                                                                                            System.out.println("\nREGISTRO ESCOLHIDO: \n" + rpd);

                                                                                                            String novoValor = gui.pegarNovoValorRpd();
                                                                                                            rpd.setObservacao(novoValor);
                                                                                                            String coluna = "OBSERVACAO";

                                                                                                            if (registroProfDescDAO.alterarRegistroProfessorDescricao(rpd, coluna)) {
                                                                                                                System.out.println("\nREGISTRO ALTERADO COM SUCESSO");
                                                                                                            } else {
                                                                                                                System.out.println("\nNAO FOI POSSIVEL ALTERAR O REGISTRO");
                                                                                                            }
                                                                                                        } else {
                                                                                                            System.out.println("\nID DE REGISTRO INVÁLIDO");
                                                                                                        }
                                                                                                    } else {
                                                                                                        System.out.println("\nALUNO ESCOLHIDO NAO TEM DESCRIOÇÕES PARA ESSE REGISTRO");
                                                                                                    }
                                                                                                } else {
                                                                                                    System.out.println("\nID DE ALUNO INVÁLIDO");
                                                                                                }
                                                                                            } else {
                                                                                                System.out.println("\nNENHUM ALUNO CADASTRO NA TURMA DESSE REGISTRO");
                                                                                            }
                                                                                        } else {
                                                                                            System.out.println("\nID DE REGISTO INVÁLIDO");
                                                                                        }
                                                                                    } else {
                                                                                        System.out.println("\nNENHUM REGISTRO DE TURMA CADASTRADO POR VOCE");
                                                                                    }
                                                                                    break;
                                                                                //EXLUIR REGISTRO
                                                                                case 4:
                                                                                    registrosProfessor = registroProfDAO.listarRegistroProfessor(Util.getUsuarioLogado());

                                                                                    if (!registrosProfessor.isEmpty()) {
                                                                                        System.out.println("\nLISTA DOS REGISTROS DE TURMAS: ");
                                                                                        for (RegistroProfessor rp : registrosProfessor) {
                                                                                            System.out.println(rp);
                                                                                        }

                                                                                        long idRegistro = gui.escolherRegistro();
                                                                                        RegistroProfessor rp = registroProfDAO.buscarRegistroProfessor(idRegistro, Util.getUsuarioLogado());

                                                                                        if (rp != null) {
                                                                                            System.out.println("\nREGISTRO ESCOLHIDO: \n" + rp);
                                                                                            List<Aluno> alunos = alunoDAO.listarAlunosTurma(rp.getTurma());

                                                                                            if (!alunos.isEmpty()) {
                                                                                                System.out.println("\nLISTA DE ALUNOS: ");
                                                                                                for (Aluno a : alunos) {
                                                                                                    System.out.println(a);
                                                                                                }

                                                                                                long idAluno = gui.escolherAluno();
                                                                                                Aluno aluno = alunoDAO.buscarAlunosTurma(idAluno, rp.getTurma());

                                                                                                if (aluno != null) {
                                                                                                    System.out.println("\nALUNO ESCOLHIDO: \n" + aluno);
                                                                                                    List<RegistroProfessorDescricao> registrosProfessorDescricao = registroProfDescDAO.listarRegistroProfessorDescricao(aluno, Util.getUsuarioLogado());

                                                                                                    if (!registrosProfessorDescricao.isEmpty()) {
                                                                                                        System.out.println("\nLISTA DOS REGISTROS DE ALUNOS: ");
                                                                                                        for (RegistroProfessorDescricao rpd : registrosProfessorDescricao) {
                                                                                                            System.out.println(rpd);
                                                                                                        }

                                                                                                        long id = gui.escolherRegistroDesc();
                                                                                                        RegistroProfessorDescricao rpd = registroProfDescDAO.buscarRegistroProfessorDescricao(id, Util.getUsuarioLogado());

                                                                                                        if (rpd != null) {
                                                                                                            System.out.println("\nREGISTRO ESCOLHIDO: \n" + rpd);

                                                                                                            if (registroProfDescDAO.excluirRegistroProfessor(rpd)) {
                                                                                                                System.out.println("\nREGISTRO EXCLUIDO COM SUCESSO");
                                                                                                            } else {
                                                                                                                System.out.println("\nNAO FOI POSSIVEL EXCLUIR O REGISTRO");
                                                                                                            }
                                                                                                        } else {
                                                                                                            System.out.println("\nID DE REGISTRO INVALIDO");
                                                                                                        }
                                                                                                    } else {
                                                                                                        System.out.println("\nALUNO ESCOLHIDO NAO TEM DESCRIOÇÕES PARA ESSE REGISTRO");
                                                                                                    }
                                                                                                } else {
                                                                                                    System.out.println("\nID DE ALUNO INVÁLIDO");
                                                                                                }
                                                                                            } else {
                                                                                                System.out.println("\nNENHUM ALUNO CADASTRO NA TURMA DESSE REGISTRO");
                                                                                            }
                                                                                        } else {
                                                                                            System.out.println("\nID DE REGISTO INVÁLIDO");
                                                                                        }
                                                                                    } else {
                                                                                        System.out.println("\nNENHUM REGISTRO DE TURMA CADASTRADO POR VOCE");
                                                                                    }
                                                                                    break;
                                                                                //GERAR RELATORIO
                                                                                case 5:
                                                                                    registrosProfessor = registroProfDAO.listarRegistroProfessor(Util.getUsuarioLogado());

                                                                                    if (!registrosProfessor.isEmpty()) {
                                                                                        System.out.println("\nLISTA DOS REGISTROS DE TURMAS: ");
                                                                                        for (RegistroProfessor rp : registrosProfessor) {
                                                                                            System.out.println(rp);
                                                                                        }

                                                                                        long idRegistro = gui.escolherRegistro();
                                                                                        RegistroProfessor rp = registroProfDAO.buscarRegistroProfessor(idRegistro, Util.getUsuarioLogado());

                                                                                        if (rp != null) {
                                                                                            System.out.println("\nREGISTRO ESCOLHIDO: \n" + rp);
                                                                                            List<RegistroProfessorDescricao> registrosProfessorDescricao = registroProfDescDAO.listarRegistroProfessorDescricaoTurma(rp.getTurma(), Util.getUsuarioLogado());
                                                                                            List<Aluno> alunos = alunoDAO.listarAlunosTurma(rp.getTurma());
                                                                                            for (RegistroProfessorDescricao rpd : registrosProfessorDescricao) {
                                                                                                System.out.println(rpd);
                                                                                            }

                                                                                            if (!registrosProfessorDescricao.isEmpty()) {
                                                                                                Path pathDir = Paths.get("./Relatorios/" + rp.getTurma().getEscola().getNome() + "/RelatoriosEspecificos/" + rp.getTurma().getCurso().getNome());
                                                                                                String pathArq = pathDir + "/" + rp.getTurma().getNome() + ".pdf";

                                                                                                try {
                                                                                                    if (!Files.exists(pathDir)) {
                                                                                                        Files.createDirectories(pathDir);
                                                                                                    }

                                                                                                    Document document = new Document();
                                                                                                    PdfWriter.getInstance(document, new FileOutputStream(pathArq));

                                                                                                    document.open();

                                                                                                    for (Aluno a : alunos) {
                                                                                                        document.add(new Paragraph(a.getNome(), FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18)));
                                                                                                        for (RegistroProfessorDescricao rpd : registrosProfessorDescricao) {
                                                                                                            
                                                                                                            if (rpd.getAluno().getId() == a.getId()) {
                                                                                                                document.add(new Paragraph(rpd.getRegistro().getDtCriacao().format(df)));
                                                                                                                document.add(new Paragraph("Professor: " + rpd.getRegistro().getProfessor().getPessoa().getNome()));
                                                                                                                document.add(new Paragraph("Revisao Geral: " + rpd.getRegistro().getRevisaoGeral()));
                                                                                                                document.add(new Paragraph("Observacao sobre aluno/a: " + rpd.getObservacao()));
                                                                                                                document.add(new Paragraph("\n"));
                                                                                                            }
                                                                                                        }
                                                                                                        document.add(new Paragraph("\n"));
                                                                                                    }

                                                                                                    document.close();

                                                                                                    System.out.println("\nRELATORIO GERADO COM SUCESSO NA PASTA " + pathArq);

                                                                                                } catch (IOException e) {
                                                                                                    System.out.println("ERRO NA CRIACAO DO RELATORIO");
                                                                                                } catch (DocumentException e) {
                                                                                                    System.out.println("ERRO NA CRIACAO DO RELATORIO");
                                                                                                }
                                                                                            } else {
                                                                                                System.out.println("\nNENHUM REGISTRO DESCRICAO CADASTRADO PARA ESSE REGISTRO");
                                                                                            }
                                                                                        } else {
                                                                                            System.out.println("\nID DE REGISTO INVÁLIDO");
                                                                                        }
                                                                                    } else {
                                                                                        System.out.println("\nNENHUM REGISTRO DE TURMA CADASTRADO POR VOCE");
                                                                                    }
                                                                                    break;
                                                                                //VOLTAR PARA O MENU ANTERIOR
                                                                                case 6:
                                                                                    opcRegistroProfDesc = 7;
                                                                                    break;
                                                                                //ENCERRAR O PROGRAMA
                                                                                case 7:
                                                                                    System.out.println("\nENCERRANDO PROGRAMA. . .");
                                                                                    opcRegistroProfDesc = 7;
                                                                                    opcRelatorios = 5;
                                                                                    opcFuncionario = 4;
                                                                                    opcLogin = 2;
                                                                                    break;
                                                                                default:
                                                                                    System.out.println("\nOPÇÃO INVÁLIDA");
                                                                            }
                                                                        } catch (NumberFormatException e) {
                                                                            System.out.println("\nENTRADA INVÁLIDA!");
                                                                        } catch (NullPointerException e) {
                                                                            System.out.println("\nERRO NA INTERAÇÃO COM O BANCO");
                                                                        }
                                                                    }
                                                                    break;
                                                                //VIDA ACADEMICA
                                                                case 3:
                                                                    int opcVidaAcademica = 0;

                                                                    while (opcVidaAcademica != 7) {
                                                                        try {
                                                                            opcVidaAcademica = gui.menuVidaAcademica();

                                                                            switch (opcVidaAcademica) {
                                                                                //CRIAR VIDA ACADEMICA
                                                                                case 1:
                                                                                    List<Turma> turmas = turmaDAO.listarTurmas(escolaUser);

                                                                                    if (!turmas.isEmpty()) {
                                                                                        System.out.println("\nLISTA DE TURMAS: ");
                                                                                        for (Turma t : turmas) {
                                                                                            System.out.println(t);
                                                                                        }

                                                                                        long id = gui.escolherTurma();
                                                                                        Turma turma = turmaDAO.buscarTurma(id, escolaUser);

                                                                                        if (turma != null) {
                                                                                            System.out.println("\nTURMA ESCOLHIDA: \n" + turma);
                                                                                            List<Aluno> alunos = alunoDAO.listarAlunosTurma(turma);

                                                                                            if (!alunos.isEmpty()) {
                                                                                                for (Aluno a : alunos) {
                                                                                                    System.out.println(a);
                                                                                                }
                                                                                                long idAluno = gui.escolherAluno();
                                                                                                Aluno aluno = alunoDAO.buscarAlunosTurma(idAluno, turma);

                                                                                                if (aluno != null) {
                                                                                                    System.out.println("\nALUNO ESCOLHIDO: \n" + aluno);
                                                                                                    VidaAcademica va  = gui.criarVidaAcademica(turma, aluno);

                                                                                                    if (vidaAcademicaDAO.adicionarVidaAcademica(va)) {
                                                                                                        System.out.println("\nREGISTRO CADASTRADO COM SUCESSO");
                                                                                                    } else {
                                                                                                        System.out.println("\nNÃO FOI POSSIVEL CADASTRAR SEU REGISTRO");
                                                                                                    }
                                                                                                } else {
                                                                                                    System.out.println("\nID DE ALUNO INVÁLIDOA");
                                                                                                }
                                                                                            } else {
                                                                                                System.out.println("\nNENHUM ALUNO CADASTRADO NA TURMA ESCOLHIDA");
                                                                                            }
                                                                                        } else {
                                                                                            System.out.println("\nID DE TURMA INVÁLIDO");
                                                                                        }
                                                                                    } else {
                                                                                        System.out.println("\nNENHUMA TURMA CADASTRADA NA SUA ESCOLA");
                                                                                    }
                                                                                    break;
                                                                                //MOSTRAR VIDA ACADEMICA
                                                                                case 2:
                                                                                    turmas = turmaDAO.listarTurmas(escolaUser);

                                                                                    if (!turmas.isEmpty()) {
                                                                                        System.out.println("\nLISTA DE TURMAS: ");
                                                                                        for (Turma t : turmas) {
                                                                                            System.out.println(t);
                                                                                        }

                                                                                        long id = gui.escolherTurma();
                                                                                        Turma turma = turmaDAO.buscarTurma(id, escolaUser);

                                                                                        if (turma != null) {
                                                                                            System.out.println("\nTURMA ESCOLHIDA: \n" + turma);
                                                                                            List<Aluno> alunos = alunoDAO.listarAlunosTurma(turma);

                                                                                            if (!alunos.isEmpty()) {
                                                                                                System.out.println("\nLISTA DE ALUNOS: ");
                                                                                                for (Aluno a : alunos) {
                                                                                                    System.out.println(a);
                                                                                                }
                                                                                                long idAluno = gui.escolherAluno();
                                                                                                Aluno aluno = alunoDAO.buscarAlunosTurma(idAluno, turma);

                                                                                                if (aluno != null) {
                                                                                                    System.out.println("\nALUNO ESCOLHIDO: \n" + aluno);
                                                                                                    List<VidaAcademica> vidasAcademica = vidaAcademicaDAO.listarVidaAcademica(aluno, escolaUser);

                                                                                                    if (!vidasAcademica.isEmpty()) {
                                                                                                        System.out.println("\nLISTA DOS REGISTROS DE VIDA ACADEMICA: ");
                                                                                                        for (VidaAcademica va  : vidasAcademica) {
                                                                                                            System.out.println(va);
                                                                                                        }
                                                                                                    } else {
                                                                                                        System.out.println("\nNENHUM REGISTRO PARA ESSE ALUNO");
                                                                                                    }
                                                                                                } else {
                                                                                                    System.out.println("\nID DE ALUNO INVÁLIDOA");
                                                                                                }
                                                                                            } else {
                                                                                                System.out.println("\nNENHUM ALUNO CADASTRADO NA TURMA ESCOLHIDA");
                                                                                            }
                                                                                        } else {
                                                                                            System.out.println("\nID DE TURMA INVÁLIDO");
                                                                                        }
                                                                                    } else {
                                                                                        System.out.println("\nNENHUMA TURMA CADASTRADA NA SUA ESCOLA");
                                                                                    }
                                                                                    break;
                                                                                //ALTERAR VIDA ACADEMICA
                                                                                case 3:
                                                                                    turmas = turmaDAO.listarTurmas(escolaUser);

                                                                                    if (!turmas.isEmpty()) {
                                                                                        System.out.println("\nLISTA DE TURMAS: ");
                                                                                        for (Turma t : turmas) {
                                                                                            System.out.println(t);
                                                                                        }

                                                                                        long id = gui.escolherTurma();
                                                                                        Turma turma = turmaDAO.buscarTurma(id, escolaUser);

                                                                                        if (turma != null) {
                                                                                            System.out.println("\nTURMA ESCOLHIDA: \n" + turma);
                                                                                            List<Aluno> alunos = alunoDAO.listarAlunosTurma(turma);

                                                                                            if (!alunos.isEmpty()) {
                                                                                                System.out.println("\nLISTA DE ALUNOS: ");
                                                                                                for (Aluno a : alunos) {
                                                                                                    System.out.println(a);
                                                                                                }
                                                                                                long idAluno = gui.escolherAluno();
                                                                                                Aluno aluno = alunoDAO.buscarAlunosTurma(idAluno, turma);

                                                                                                if (aluno != null) {
                                                                                                    System.out.println("\nALUNO ESCOLHIDO: \n" + aluno);
                                                                                                    List<VidaAcademica> vidasAcademica = vidaAcademicaDAO.listarVidaAcademica(aluno, escolaUser);

                                                                                                    if (!vidasAcademica.isEmpty()) {
                                                                                                        System.out.println("\nLISTA DOS REGISTROS DE VIDA ACADEMICA: ");
                                                                                                        for (VidaAcademica va  : vidasAcademica) {
                                                                                                            System.out.println(va);
                                                                                                        }

                                                                                                        long idVidaAcademica = gui.escolherVidaAcademica();
                                                                                                        VidaAcademica vidaAlterar = vidaAcademicaDAO.buscarVidaAcademica(idVidaAcademica, turma);

                                                                                                        if (vidaAlterar != null) {
                                                                                                            System.out.println("\nREGISTRO ESCOLHIDO: \n" + vidaAlterar);
                                                                                                            int atrAlterar = gui.escolherAtributoVidaAcademica();

                                                                                                            if (atrAlterar < 1 || atrAlterar > 2) {
                                                                                                                System.out.println("\nOPÇÃO INVALIDA");
                                                                                                            } else {
                                                                                                                String novoValor = gui.pegarNovoValorAtributo();
                                                                                                                String coluna;

                                                                                                                if (atrAlterar == 1) {
                                                                                                                    vidaAlterar.setTipo(novoValor);
                                                                                                                    coluna = "TIPO";
                                                                                                                } else {
                                                                                                                    vidaAlterar.setDescricao(novoValor);
                                                                                                                    coluna = "DESCRICAO";
                                                                                                                }

                                                                                                                if (vidaAcademicaDAO.alterarVidaAcademica(vidaAlterar, coluna)) {
                                                                                                                    System.out.println("\nREGISTRO ALTERADO COM SUCESSO");
                                                                                                                } else {
                                                                                                                    System.out.println("\nNAO FOI POSSIVEL ALTERAR O REGISTRO");
                                                                                                                }
                                                                                                            }
                                                                                                        } else {
                                                                                                            System.out.println("\nID DE REGISTRO INVÁLIDO");
                                                                                                        }
                                                                                                    } else {
                                                                                                        System.out.println("\nNENHUM REGISTRO PARA ESSE ALUNO");
                                                                                                    }
                                                                                                } else {
                                                                                                    System.out.println("\nID DE ALUNO INVÁLIDOA");
                                                                                                }
                                                                                            } else {
                                                                                                System.out.println("\nNENHUM ALUNO CADASTRADO NA TURMA ESCOLHIDA");
                                                                                            }
                                                                                        } else {
                                                                                            System.out.println("\nID DE TURMA INVÁLIDO");
                                                                                        }
                                                                                    } else {
                                                                                        System.out.println("\nNENHUMA TURMA CADASTRADA NA SUA ESCOLA");
                                                                                    }
                                                                                    break;
                                                                                //DELETAR VIDA ACADEMICA
                                                                                case 4:
                                                                                    turmas = turmaDAO.listarTurmas(escolaUser);

                                                                                    if (!turmas.isEmpty()) {
                                                                                        System.out.println("\nLISTA DE TURMAS: ");
                                                                                        for (Turma t : turmas) {
                                                                                            System.out.println(t);
                                                                                        }

                                                                                        long id = gui.escolherTurma();
                                                                                        Turma turma = turmaDAO.buscarTurma(id, escolaUser);

                                                                                        if (turma != null) {
                                                                                            System.out.println("\nTURMA ESCOLHIDA: \n" + turma);
                                                                                            List<Aluno> alunos = alunoDAO.listarAlunosTurma(turma);

                                                                                            if (!alunos.isEmpty()) {
                                                                                                System.out.println("\nLISTA DE ALUNOS: ");
                                                                                                for (Aluno a : alunos) {
                                                                                                    System.out.println(a);
                                                                                                }

                                                                                                long idAluno = gui.escolherAluno();
                                                                                                Aluno aluno = alunoDAO.buscarAlunosTurma(idAluno, turma);

                                                                                                if (aluno != null) {
                                                                                                    System.out.println("\nALUNO ESCOLHIDO: \n" + aluno);
                                                                                                    List<VidaAcademica> vidasAcademica = vidaAcademicaDAO.listarVidaAcademica(aluno, escolaUser);

                                                                                                    if (!vidasAcademica.isEmpty()) {
                                                                                                        System.out.println("\nLISTA DOS REGISTROS DE VIDA ACADEMICA: ");
                                                                                                        for (VidaAcademica va  : vidasAcademica) {
                                                                                                            System.out.println(va);
                                                                                                        }

                                                                                                        long idExcluir = gui.escolherVidaAcademica();
                                                                                                        VidaAcademica vidaEscluir = vidaAcademicaDAO.buscarVidaAcademica(idExcluir, turma);

                                                                                                        if (vidaEscluir != null) {
                                                                                                            System.out.println("\nREGISTRO ESCOLHIDO: \n" + vidaEscluir);

                                                                                                            if (vidaAcademicaDAO.excluirVidaAcademica(vidaEscluir)) {
                                                                                                                System.out.println("\nREGISTRO EXCLUIDO COM SUCESSO");
                                                                                                            } else {
                                                                                                                System.out.println("\nNAO FOI POSSIVEL EXCLUIR O REGISTRO");
                                                                                                            }
                                                                                                        } else {
                                                                                                            System.out.println("\nID DE REGISTRO INVÁLIDO");
                                                                                                        }
                                                                                                    } else {
                                                                                                        System.out.println("\nNENHUM REGISTRO PARA ESSE ALUNO");
                                                                                                    }
                                                                                                } else {
                                                                                                    System.out.println("\nID DE ALUNO INVÁLIDOA");
                                                                                                }
                                                                                            } else {
                                                                                                System.out.println("\nNENHUM ALUNO CADASTRADO NA TURMA ESCOLHIDA");
                                                                                            }
                                                                                        } else {
                                                                                            System.out.println("\nID DE TURMA INVÁLIDO");
                                                                                        }
                                                                                    } else {
                                                                                        System.out.println("\nNENHUMA TURMA CADASTRADA NA SUA ESCOLA");
                                                                                    }
                                                                                    break;
                                                                                //GERAR RELATORIO DE ALUNO ESPECIFICO
                                                                                case 5:
                                                                                    turmas = turmaDAO.listarTurmas(escolaUser);

                                                                                    if (!turmas.isEmpty()) {
                                                                                        System.out.println("\nLISTA DE TURMAS: ");
                                                                                        for (Turma t : turmas) {
                                                                                            System.out.println(t);
                                                                                        }
                                                                                        long id = gui.escolherTurma();
                                                                                        Turma turma = turmaDAO.buscarTurma(id, escolaUser);

                                                                                        if (turma != null) {
                                                                                            System.out.println("\nTURMA ESCOLHIDA: \n" + turma);
                                                                                            List<Aluno> alunos = alunoDAO.listarAlunosTurma(turma);

                                                                                            if (!alunos.isEmpty()) {
                                                                                                System.out.println("\nLISTA DE ALUNOS: ");
                                                                                                for (Aluno a : alunos) {
                                                                                                    System.out.println(a);
                                                                                                }

                                                                                                long idAluno = gui.escolherAluno();
                                                                                                Aluno aluno = alunoDAO.buscarAlunosTurma(idAluno, turma);

                                                                                                if (aluno != null) {
                                                                                                    System.out.println("\nALUNO ESCOLHIDO: \n" + aluno);
                                                                                                    List<VidaAcademica> vidasAcademica = vidaAcademicaDAO.listarVidaAcademica(aluno, escolaUser);

                                                                                                    if (!vidasAcademica.isEmpty()) {
                                                                                                        Path pathDir = Paths.get("./Relatorios/" + vidasAcademica.get(0).getTurma().getEscola().getNome() + "/RelatoriosVidaAcademica/" + aluno.getNome());
                                                                                                        String pathArq = pathDir + "/" + aluno.getNome() + ".pdf";
                                                                                                        String pathImgString = "./imgs";

                                                                                                        try {
                                                                                                            if (!Files.exists(pathDir)) {
                                                                                                                Files.createDirectories(pathDir);
                                                                                                            }

                                                                                                            Document document = new Document();
                                                                                                            PdfWriter.getInstance(document, new FileOutputStream(pathArq));

                                                                                                            document.open();

                                                                                                            pathImgString += "/" + aluno.getId() + ".png";
                                                                                                            Path pathImg = Paths.get(pathImgString);

                                                                                                            if (Files.exists(pathImg)) {
                                                                                                                Image imagem = Image.getInstance(pathImgString);
                                                                                                                imagem.scaleToFit(250, 250);
                                                                                                                imagem.setAlignment(Image.ALIGN_LEFT);

                                                                                                                document.add(imagem);
                                                                                                            }
                                                                                                            Paragraph p = new Paragraph(vidasAcademica.get(0).getAluno().getNome(), FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18));
                                                                                                            p.setAlignment((Element.ALIGN_CENTER));
                                                                                                            document.add(p);
                                                                                                            document.add(new Paragraph(vidasAcademica.get(0).getTurma().getNome() + " - " + vidasAcademica.get(0).getTurma().getCurso().getNome()));
                                                                                                            for (VidaAcademica vida : vidasAcademica) {
                                                                                                                document.add(new Paragraph(vida.getDtCriacao().format(df).toString()));
                                                                                                                document.add(new Paragraph(vida.getTipo() + ": " + vida.getDescricao()));
                                                                                                                document.add(new Paragraph("\n"));
                                                                                                            }

                                                                                                            document.close();
                                                                                                            System.out.println("\nRELATORIO GERADO COM SUCESSO NA PASTA " + pathArq);

                                                                                                        } catch (IOException e) {
                                                                                                            System.out.println("ERRO NA CRIACAO DO RELATORIO");
                                                                                                        } catch (DocumentException e) {
                                                                                                            System.out.println("ERRO NA CRIACAO DO RELATORIO");
                                                                                                        }
                                                                                                    } else {
                                                                                                        System.out.println("\nNENHUM REGISTRO PARA ESSE ALUNO");
                                                                                                    }
                                                                                                } else {
                                                                                                    System.out.println("\nID DE ALUNO INVÁLIDOA");
                                                                                                }
                                                                                            } else {
                                                                                                System.out.println("\nNENHUM ALUNO CADASTRADO NA TURMA ESCOLHIDA");
                                                                                            }
                                                                                        } else {
                                                                                            System.out.println("\nID DE TURMA INVÁLIDO");
                                                                                        }
                                                                                    } else {
                                                                                        System.out.println("\nNENHUMA TURMA CADASTRADA NA SUA ESCOLA");
                                                                                    }
                                                                                    break;
                                                                                //VOLTAR PARA O MENU ANTERIOR
                                                                                case 6:
                                                                                    opcVidaAcademica = 7;
                                                                                    break;
                                                                                //ENCERRAR O PROGRAMA
                                                                                case 7:
                                                                                    System.out.println("\nENCERRANDO PROGRAMA. . .");
                                                                                    opcVidaAcademica = 7;
                                                                                    opcRelatorios = 5;
                                                                                    opcFuncionario = 4;
                                                                                    opcLogin = 2;
                                                                                    break;
                                                                                default:
                                                                                    throw new AssertionError();
                                                                            }
                                                                        } catch (NumberFormatException e) {
                                                                            System.out.println("\nENTRADA INVÁLIDA!");
                                                                        } catch (NullPointerException e) {
                                                                            System.out.println("\nERRO NA INTERAÇÃO COM O BANCO");
                                                                        }
                                                                    }
                                                                    break;
                                                                //VOLTAR PARA O MENU ANTERIOR
                                                                case 4:
                                                                    opcRelatorios = 5;
                                                                    break;
                                                                //ENCERRAR O PROGRAMA
                                                                case 5:
                                                                    System.out.println("\nENCERRANDO PROGRAMA. . .");
                                                                    opcRelatorios = 5;
                                                                    opcFuncionario = 4;
                                                                    opcLogin = 2;
                                                                    break;
                                                            }
                                                        } catch (NumberFormatException e) {
                                                            System.out.println("\nENTRADA INVÁLIDA!");
                                                        } catch (NullPointerException e) {
                                                            System.out.println("\nERRO NA INTERAÇÃO COM O BANCO");
                                                        }
                                                    }
                                                    break;
                                                //VOLTAR PARA O MENU ANTERIOR
                                                case 3:
                                                    opcFuncionario = 4;
                                                    break;
                                                //ENCERRAR O PROGRAMA
                                                case 4:
                                                    System.out.println("\nENCERRANDO PROGRAMA. . .");
                                                    opcFuncionario = 4;
                                                    opcLogin = 2;
                                                    break;
                                                default:
                                                    System.out.println("\nOPÇÃO INVÁLIDA");
                                            }
                                        } catch (NumberFormatException e) {
                                            System.out.println("\nENTRADA INVÁLIDA!");
                                        } catch (NullPointerException e) {
                                            System.out.println("\nERRO NA INTERAÇÃO COM O BANCO");
                                        }
                                    }
                                } else {
                                    System.out.println("\nUSUÁRIO PRECISA ESTAR VINCULADO A UMA ESCOLA PARA ACESSAR O MENU DE FUNCIONARIOS");
                                }
                            }
                        } else {
                            System.out.println("\nLOGIN INVÁLIDO");
                        }
                        break;
                    //SAIR DO PROGRAMA
                    case 2:
                        System.out.println("\nENCERRANDO PROGRAMA. . .");
                        break;
                    default:
                        System.out.println("\nOPÇÃO INVÁLIDA");
                }
            } catch (NumberFormatException e) {
                System.out.println("\nENTRADA INVÁLIDA!");
            }
        }
    }

    public static void main(String[] args) {
        new Programa();
    }
}
