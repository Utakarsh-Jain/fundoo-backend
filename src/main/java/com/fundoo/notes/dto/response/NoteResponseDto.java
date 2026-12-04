
package com.fundoo.notes.dto.response;

import java.util.List;

/*
 * Class Name  : NoteResponseDto
 * Description : Represents note details and assigned labels
 *               returned to the client.
 * Author      : Utakarsh Jain
 * Date        : 25/11/2026
 */

public class NoteResponseDto {

    private Long id;
    private String title;
    private String description;
    private boolean pinned;
    private boolean archived;
    private boolean trashed;
    private List<LabelResponseDto> labels;

    // Initializes NoteResponseDto dependencies.
    public NoteResponseDto() {
    }

    // Initializes NoteResponseDto dependencies.
    public NoteResponseDto(
            Long id,
            String title,
            String description,
            boolean pinned,
            boolean archived,
            boolean trashed,
            List<LabelResponseDto> labels) {

        this.id = id;
        this.title = title;
        this.description = description;
        this.pinned = pinned;
        this.archived = archived;
        this.trashed = trashed;
        this.labels = labels;
    }

    // Handles get id.
    public Long getId() {
        return id;
    }

    // Handles set id.
    public void setId(Long id) {
        this.id = id;
    }

    // Handles get title.
    public String getTitle() {
        return title;
    }

    // Handles set title.
    public void setTitle(String title) {
        this.title = title;
    }

    // Handles get description.
    public String getDescription() {
        return description;
    }

    // Handles set description.
    public void setDescription(String description) {
        this.description = description;
    }

    // Handles is pinned.
    public boolean isPinned() {
        return pinned;
    }

    // Handles set pinned.
    public void setPinned(boolean pinned) {
        this.pinned = pinned;
    }

    // Handles is archived.
    public boolean isArchived() {
        return archived;
    }

    // Handles set archived.
    public void setArchived(boolean archived) {
        this.archived = archived;
    }

    // Handles is trashed.
    public boolean isTrashed() {
        return trashed;
    }

    // Handles set trashed.
    public void setTrashed(boolean trashed) {
        this.trashed = trashed;
    }

    // Handles get labels.
    public List<LabelResponseDto> getLabels() {
        return labels;
    }

    // Handles set labels.
    public void setLabels(List<LabelResponseDto> labels) {
        this.labels = labels;
    }
}

