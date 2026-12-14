package cm.enspd.phishguard.backend.commun;

import org.springframework.data.domain.Page;

import java.util.List;

/** Page de résultats de l'API (pagination ?page=&size=, section 3.7). */
public record PageDto<T>(List<T> contenu, int page, int taille, long totalElements, int totalPages) {

    public static <T> PageDto<T> de(Page<?> page, List<T> contenu) {
        return new PageDto<>(contenu, page.getNumber(), page.getSize(), page.getTotalElements(), page.getTotalPages());
    }
}
