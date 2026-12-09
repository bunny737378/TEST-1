package defpackage;

import android.content.DialogInterface;
import com.revenuecat.purchases.SimulatedStoreErrorDialogActivity;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jw3 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ jw3(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws JSONException {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                dialogInterface.dismiss();
                ((etd) obj).b();
                break;
            case 1:
                dialogInterface.dismiss();
                ((xrf) obj).b();
                break;
            case 2:
                dialogInterface.dismiss();
                ((xrf) obj).b();
                break;
            default:
                int i2 = SimulatedStoreErrorDialogActivity.q;
                ((SimulatedStoreErrorDialogActivity) obj).a();
                break;
        }
    }
}
