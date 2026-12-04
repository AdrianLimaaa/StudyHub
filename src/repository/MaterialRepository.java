package repository;

import model.Material;

import java.util.*;

public class MaterialRepository {
    private final Map<Long,Material> materiais = new HashMap<>();
    private long proximoId = 1;

    public void adicionar (Material material) {

        if (material == null) {
            throw new IllegalArgumentException("O material não pode ser nulo!");
        }

        if (material.getId() != null) {
            throw new IllegalArgumentException("Material já possui um ID atribuído!");
        }

        material.setId(proximoId);
        materiais.put(proximoId, material);
        proximoId += 1;

    }

    public  List<Material> listarTodos(){
        return new ArrayList<>(materiais.values());
    }

    public Material buscarPorId(Long id){
        return materiais.get(id);
    }

    public List<Material> buscarPorTopico(String topico){
       if (topico == null || topico.isBlank()) {
           throw new IllegalArgumentException("Tópico inválido!");
       }

       topico = topico.trim();

        List<Material> buscar = new ArrayList<>();
        for (Material material :materiais.values()) {
            if (material.getTopico().equalsIgnoreCase(topico)){
                buscar.add(material);
            }
        } return buscar;
    }

    public List<Material> buscarPorTag(String tag){
           if (tag == null || tag.isBlank()){
               throw new IllegalArgumentException("Tag inválida!");
           }

           tag = tag.trim().toUpperCase(Locale.ROOT);

            List<Material> buscar = new ArrayList<>();
        for (Material material :materiais.values()) {
            if (material.getTags().contains(tag)){
                buscar.add(material);
            }
        } return buscar;
    }

    public boolean excluir(Long id) {
        return materiais.remove(id) != null;
    }
    }

