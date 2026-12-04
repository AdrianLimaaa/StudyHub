package model;

import java.util.*;
import java.util.concurrent.ExecutionException;

public class Material {
    private Long id;
    private String nome;
    private String descricao;
    private String link;
    private String topico;
    private Set<String> tags;

    public Material (String nome,String descricao,String link, String topico, Set<String> tags){
        setNome(nome);
        setDescricao(descricao);
        setLink(link);
        setTopico(topico);
        setTags(tags);
    }






    public Long getId() {
        return id;
    }
    public String getNome() {
        return nome;
    }
    public String getDescricao(){
        return descricao;
    }
    public String getLink() {
        return link;
    }
    public String getTopico() {
        return topico;
    }
    public Set<String> getTags() {return new HashSet<>(this.tags);}









    public void setId(Long id){
        if (this.id != null) {
            throw new IllegalStateException("O ID já foi atribuido!");
        } else if (id == null || id <= 0) {
            throw new IllegalArgumentException("O ID invalido");
        }
        this.id = id;
    }

    public void setNome (String nome) {
        if (nome == null){
            throw new IllegalArgumentException("Nome inválido!");
        }

        nome = nome.trim();

        if (nome.isBlank()) {
            throw new IllegalArgumentException("Nome inválido!");
        }

        this.nome = nome;
    }

    public void setDescricao(String descricao){
        if (descricao == null) {
            this.descricao = "";
            return;
        }

        this.descricao = descricao.trim();
    }

    public void setLink(String link) {
        if (link == null || link.isBlank()){
            this.link = "";
            return;
        }

        link = link.trim();

        if (link.startsWith("http://") || link.startsWith("https://")){
            this.link = link;
            return;
        }

        this.link = "https://" + link;
    }

    public void setTopico(String topico) {
        if (topico == null){
            throw new IllegalArgumentException("Tópico inválido!");
        }

        topico = topico.trim();

        if (topico.isBlank()){
            throw new IllegalArgumentException("Tópico inválido!");
        }


        this.topico = topico;
    }

    private void setTags(Set<String> tags) {
        if (tags == null || tags.isEmpty()) {
            this.tags = new HashSet<>();
            return;
        }
        Set<String> lista = new HashSet<>();

        for (String tag : tags) {
            if (tag == null || tag.isBlank()) {
                continue;
            }
            lista.add(tag.trim().toUpperCase(Locale.ROOT));
        }
        this.tags = lista;
    }





    public boolean adicionarTag(String tag) {
        if (tag == null || tag.isBlank()){
            throw new IllegalArgumentException("Tag inválida!");
        }
        return tags.add(tag.trim().toUpperCase(Locale.ROOT));
    }
    public boolean removerTag(String tag) {
        if (tag == null || tag.isBlank()){
            throw new IllegalArgumentException("Tag inválida!");
        }
        return tags.remove(tag.trim().toUpperCase(Locale.ROOT));
    }



}
