package com.example.intel.common.dto.tag;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

@NoArgsConstructor
@Data
@Accessors(chain = true)
@EqualsAndHashCode(of = {"tag","tagName"})
public class GroupTagDTO {

    /**
     * type
     */
    private String tag;
    /**
     * typeName
     */
    private String tagName;
    /**
     * singleSelect
     */
    private Boolean singleSelect;
    /**
     * children
     */
    private List<ChildrenDTO> children;

    /**
     * ChildrenDTO
     */
    @NoArgsConstructor
    @Data
    @Accessors(chain = true)
    @EqualsAndHashCode(of = {"id","tagName"})
    public static class ChildrenDTO {
        /**
         * id
         */
        private Long id;
        /**
         * tagName
         */
        private String tagName;
    }
}
