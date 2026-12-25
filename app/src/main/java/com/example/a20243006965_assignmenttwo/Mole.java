package com.example.a20243006965_assignmenttwo;

import android.widget.ImageView;

/**
 * One hole of the 3 x 3 game grid (Appendix D, UML Class Diagram).
 * <p>
 * A {@code Mole} owns the {@link ImageView} of a single hole and remembers whether a
 * mole is currently showing in it. {@link GameLogic} controls the grid through a list
 * of nine {@code Mole} objects instead of nine hard-coded views.
 */
public class Mole {

    /** Position of the hole in the grid: 0 to 8, in reading order (left to right, top to bottom). */
    private int index;

    /** Image of the hole; its drawable shows either the empty hole or the mole. */
    private ImageView imageView;

    /** True while a mole is showing in this hole. */
    private boolean isVisible;

    /**
     * Creates the mole of one hole.
     *
     * @param index     position of the hole in the grid, 0 to 8
     * @param imageView image of the hole
     */
    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        this.isVisible = false;
    }

    /**
     * Returns the position of this hole in the grid.
     *
     * @return the grid index, 0 to 8
     */
    public int getIndex() {
        return index;
    }

    /**
     * Returns the image of the hole.
     *
     * @return the ImageView that shows this hole
     */
    public ImageView getImageView() {
        return imageView;
    }

    /**
     * Returns whether a mole is showing in this hole.
     *
     * @return true while a mole is showing
     */
    public boolean isVisible() {
        return isVisible;
    }

    /**
     * Shows or hides the mole and updates the image of the hole to match.
     *
     * @param visible true to show the mole, false to show the empty hole
     */
    public void setVisible(boolean visible) {
        this.isVisible = visible;
        imageView.setImageResource(visible ? R.drawable.img_with_mole : R.drawable.img_without_mole);
    }
}
