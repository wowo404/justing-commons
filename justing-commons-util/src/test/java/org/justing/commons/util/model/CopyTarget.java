package org.justing.commons.util.model;

import lombok.Data;

import java.util.List;

@Data
public class CopyTarget extends CopySource {
    private List<CopyTarget> copyTargets;
}
