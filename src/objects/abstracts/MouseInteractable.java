package objects.abstracts;

import java.awt.event.MouseEvent;

public interface MouseInteractable {
    public void onHover(MouseEvent e);

    public void onClick(MouseEvent e);
}
