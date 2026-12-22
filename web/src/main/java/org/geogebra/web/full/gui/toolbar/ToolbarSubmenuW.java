package org.geogebra.web.full.gui.toolbar;

import org.geogebra.common.euclidian.EuclidianConstants;
import org.geogebra.common.euclidian.event.PointerEventType;
import org.geogebra.common.kernel.prover.Supported;
import org.geogebra.common.main.ProverSettings;
import org.geogebra.web.full.css.GuiResources;
import org.geogebra.web.full.gui.app.GGWToolBar;
import org.geogebra.web.full.gui.images.AppResources;
import org.geogebra.web.full.gui.laf.GLookAndFeel;
import org.geogebra.web.html5.gui.util.ClickStartHandler;
import org.geogebra.web.html5.gui.util.ListItem;
import org.geogebra.web.html5.gui.util.NoDragImage;
import org.geogebra.web.html5.gui.util.UnorderedList;
import org.geogebra.web.html5.main.AppW;

import com.google.gwt.dom.client.Style;
import com.google.gwt.dom.client.Style.Unit;
import com.google.gwt.user.client.ui.FlowPanel;
import com.google.gwt.user.client.ui.Image;
import com.google.gwt.user.client.ui.Label;

/**
 * Submenu for ModeToggleMenu. This extension is needed so that this FlowPanel
 * can act as a popup.
 * 
 * @author bencze
 */
public class ToolbarSubmenuW extends FlowPanel {

	/**
	 * Application
	 */
	protected AppW app;

	/**
	 * Panel containing the arrow.
	 */
	private FlowPanel submenuArrow;

	/**
	 * Item list containing the submenu items.
	 */
	protected UnorderedList itemList;

	/**
	 * Index in top level toolbar
	 */
	int order;

	/**
	 * Creates the sub menu, sets the stylename, and creates the child elements.
	 */
	public ToolbarSubmenuW(AppW app, int order) {
		this.app = app;
		this.order = order;
		setStyleName("toolbar_submenu");
		initGui();
	}

	protected void initGui() {
		submenuArrow = new FlowPanel();
		submenuArrow
				.add(new Image(GuiResources.INSTANCE.arrow_submenu_up()));
		submenuArrow.setStyleName("submenuArrow");
		add(submenuArrow);

		itemList = new UnorderedList();
		itemList.setStyleName("submenuContent");
		setMaxHeight((int) app.getHeight() - GLookAndFeel.TOOLBAR_OFFSET);
		add(itemList);
		// catch the events to make sure scrollbar is usable when present
		ClickStartHandler.init(this, new ClickStartHandler(false, true) {
			@Override
			public void onClickStart(int x, int y, PointerEventType type) {
				// nothing to do here
			}
		});
	}

	@Override
	public void setVisible(boolean visible) {
		super.setVisible(visible);
		setStyleName("visible", visible);
		if (visible) {
			app.invokeLater(new Runnable() {

				@Override
				public void run() {
					if (itemList.getOffsetWidth()
							+ ToolbarSubmenuW.this.order * 45 > app
									.getWidth()) {
						itemList.getElement().getStyle().setLeft(
								app.getWidth() - 45 * ToolbarSubmenuW.this.order
										- itemList.getOffsetWidth() - 10,
								Unit.PX);
					}
				}
			});
		}
	}

	@Override
	public boolean isVisible() {
		return getElement().hasClassName("visible");
	}

	/**
	 * Creates a list item, adds an image and a label with the specified mode,
	 * and adds it to the submenu list.
	 * 
	 * @param addMode
	 *            the mode to be used with this item
	 * @return the newly created {@code ListItem}
	 */
	public ListItem addItem(int addMode) {
		ListItem listItem = createListItem(addMode);
		listItem.getElement().setAttribute("mode", addMode + "");
		itemList.add(listItem);

		return listItem;
	}

	protected ListItem createListItem(int mode) {
		ListItem listItem = new ListItem();
		Image image = createImage(mode);
		Label label = createLabel(mode);

		updateProofStyle(label, mode);

		listItem.add(image);
		listItem.add(label);
		return listItem;
	}

	private void updateProofStyle(Label label, int mode) {
		double support = Supported.supported(ProverSettings.get().proverEngine, mode);
		Style style = label.getElement().getStyle();
		style.clearFontWeight();
		style.clearFontStyle();
		if (support == 1) {
			style.setFontWeight(Style.FontWeight.BOLD);
		} else if (support > 0) {
			style.setFontStyle(Style.FontStyle.ITALIC);
		}
	}

	/** Refresh labels after the prover engine setting changes. */
	public void updateProofStyles() {
		for (int i = 0; i < itemList.getWidgetCount(); i++) {
			ListItem item = (ListItem) itemList.getWidget(i);
			// The mobile submenu contains only icons.
			if (item.getWidgetCount() > 1 && item.getWidget(1) instanceof Label) {
				int mode = Integer.parseInt(item.getElement().getAttribute("mode"));
				updateProofStyle((Label) item.getWidget(1), mode);
			}
		}
	}

	protected Image createImage(int mode) {
		NoDragImage img = new NoDragImage(AppResources.INSTANCE.empty(), 32);

		GGWToolBar.getImageResource(mode, app, img);
		// temporary opacity fix until all the icons will be renewed
		if (mode == EuclidianConstants.MODE_IMAGE
				|| mode == EuclidianConstants.MODE_TEXTFIELD_ACTION
				|| mode == EuclidianConstants.MODE_PEN
				|| mode == EuclidianConstants.MODE_FREEHAND_SHAPE
				|| mode == EuclidianConstants.MODE_ERASER) {
			img.addStyleName("mowPanelButton");
		}
		if (mode == EuclidianConstants.MODE_IMAGE
				|| mode == EuclidianConstants.MODE_DELETE) {
			img.addStyleName("plusPadding");
		}
		return img;
	}

	protected Label createLabel(int mode) {
		return new Label(app.getToolName(mode));
	}

	/**
	 * @return Item list containing the menu items
	 */
	public UnorderedList getItemList() {
		return itemList;
	}

	public void setMaxHeight(int d) {
		itemList.getElement().getStyle().setProperty("maxHeight", d + "px");
	}
}
