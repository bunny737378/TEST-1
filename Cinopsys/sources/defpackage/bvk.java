package defpackage;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.billingclient.api.ProxyBillingActivity;
import java.lang.ref.WeakReference;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class bvk extends vhk {
    public final WeakReference g;
    public final vtk h;

    public bvk(WeakReference weakReference, vtk vtkVar) {
        super("com.android.vending.billing.IInAppBillingServiceCallback", (byte) 2);
        this.g = weakReference;
        this.h = vtkVar;
    }

    @Override // defpackage.vhk
    public final boolean H(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            return false;
        }
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) ssk.a(parcel);
        vhk.J(parcel);
        vtk vtkVar = this.h;
        if (vtkVar == null) {
            nuk.h("BillingClient", "Unable to send result for in-app messaging");
        } else if (bundle == null) {
            vtkVar.send(0, null);
        } else {
            Activity activity = (Activity) this.g.get();
            PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("KEY_LAUNCH_INTENT");
            if (activity == null || pendingIntent == null) {
                vtkVar.send(0, null);
                nuk.h("BillingClient", "Unable to launch intent for in-app messaging");
            } else {
                try {
                    Intent intent = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                    intent.putExtra("in_app_message_result_receiver", vtkVar);
                    intent.putExtra("IN_APP_MESSAGE_INTENT", pendingIntent);
                    activity.startActivity(intent);
                } catch (CancellationException e) {
                    vtkVar.send(0, null);
                    nuk.i("BillingClient", "Exception caught while launching intent for in-app messaging.", e);
                }
            }
        }
        parcel2.writeNoException();
        return true;
    }
}
