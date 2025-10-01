package org.post_hub.controller;

import org.post_hub.model.Label;
import org.post_hub.model.Status;
import org.post_hub.repository.LabelRepository;

import java.util.List;

public class LabelController {
    private final LabelRepository labelRepository;

    public LabelController(LabelRepository labelRepository) {
        this.labelRepository = labelRepository;
    }

    public Label createLabel(String name) {
        Label newLabel = new Label();
        newLabel.setName(name);
        newLabel.setStatus(Status.ACTIVE);
        return labelRepository.save(newLabel);
    }

    public List<Label> getAllLabels() {
        return labelRepository.getAll();
    }

    public Label getLabelById(Long id) {
        return labelRepository.getById(id);
    }

    public Label updateLabel(Long id, String newName) {
        Label existingLabel = labelRepository.getById(id);
        if (existingLabel != null) {
            existingLabel.setName(newName);
            return labelRepository.update(existingLabel);
        }
        return null;
    }

    public void deleteLabelById(Long id) {
        labelRepository.deleteById(id);
    }
}
