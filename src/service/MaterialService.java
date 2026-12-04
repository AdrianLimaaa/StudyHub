package service;

import model.Material;
import repository.MaterialRepository;

import java.util.List;

public class MaterialService {
    private final MaterialRepository repository;

    public MaterialService(MaterialRepository repository) {
        this.repository = repository;
    }

    public void cadastrar(Material material){
        repository.adicionar(material);
    }

    public List<Material> listarTodos(){
        return repository.listarTodos();
    }

    public Material buscarPorId(Long id){
        return repository.buscarPorId(id);
    }

    public List<Material> listarPorTopico(String topico){
        return repository.buscarPorTopico(topico);
    }

    public List<Material> listarPorTag(String tag){
        return repository.buscarPorTag(tag);
    }

    public boolean excluir(Long id){
        return repository.excluir(id);
    }

    public void atualizarMaterial(Long id, String novoNome,String novaDescricao, String novoLink, String novoTopico){
        Material material = buscarPorId(id);
        if (material == null) {
            throw new IllegalArgumentException("Material não encontrado!");
        }

        //Atualizar Nome
        String nomeFinal;
        if (novoNome == null) {
            nomeFinal = material.getNome();
        } else {nomeFinal = novoNome;}

        //Atualizar Descrição
        String descricaoFinal;
        if (novaDescricao == null){
            descricaoFinal = material.getDescricao();
        } else {descricaoFinal = novaDescricao;}

        //Atualizar Link
        String linkFinal;
        if (novoLink == null) {
            linkFinal = material.getLink();
        } else {linkFinal = novoLink;}

        //Atualizar Tópico
        String topicoFinal;
        if (novoTopico == null){
            topicoFinal = material.getTopico();
        } else {topicoFinal = novoTopico;}

        Material materialFinal = new Material(nomeFinal,descricaoFinal,linkFinal,topicoFinal,material.getTags());

        material.setNome(materialFinal.getNome());
        material.setDescricao(materialFinal.getDescricao());
        material.setLink(materialFinal.getLink());
        material.setTopico(materialFinal.getTopico());
    }

    public boolean adicionarTag(Long id, String tag) {
        Material material = buscarPorId(id);
        if (material == null) {
            throw new IllegalArgumentException("Material não encontrado!");
        }
        return material.adicionarTag(tag);
    }

    public boolean removerTag(Long id, String tag) {
        Material material = buscarPorId(id);
        if (material == null) {
            throw new IllegalArgumentException("Material não encontrado!");
        }
        return material.removerTag(tag);
    }
}
