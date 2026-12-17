package org.geogebra.web.full.gui.menubar.action;

import org.geogebra.common.GeoGebraConstants;
import org.geogebra.web.full.gui.menubar.DefaultMenuAction;
import org.geogebra.web.full.main.AppWFull;

/**
 * Shows license.
 */
public class ShowLicenseAction extends DefaultMenuAction<Void> {

	@Override
	public void execute(Void item, AppWFull app) {
		String about = "GeoGebra Discovery " + GeoGebraConstants.DISCOVERY_VERSION +
				" (experimental version of GeoGebra), based on\n"
				+ "\nGeoGebra " + app.getVersionString() + " "
				+ GeoGebraConstants.BUILD_DATE;
		app.getDialogManager().showAlertDialog(about);
	}
}
