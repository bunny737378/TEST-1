package defpackage;

import android.content.Context;
import android.widget.Toast;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fng extends fu5 implements gt5 {
    public final /* synthetic */ Context A;
    public final /* synthetic */ e4a B;
    public final /* synthetic */ byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fng(byte b, e4a e4aVar, Context context) {
        super(1, d77.class, "onDriveConnectResult", "SyncPickerPage$onDriveConnectResult(Landroid/content/Context;Landroidx/compose/runtime/MutableState;Z)V", 0);
        this.z = b;
        switch (b) {
            case 1:
                this.A = context;
                this.B = e4aVar;
                super(1, d77.class, "onDriveConnectResult", "SyncPickerPage$onDriveConnectResult(Landroid/content/Context;Landroidx/compose/runtime/MutableState;Z)V", 0);
                break;
            default:
                this.A = context;
                this.B = e4aVar;
                break;
        }
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.z;
        woi woiVar = woi.a;
        e4a e4aVar = this.B;
        Context context = this.A;
        switch (b) {
            case 0:
                if (!((Boolean) obj).booleanValue()) {
                    Toast.makeText(context, R.string.sync_picker_drive_signin_failed_hint, 1).show();
                } else {
                    e4aVar.setValue(Boolean.TRUE);
                }
                break;
            default:
                if (!((Boolean) obj).booleanValue()) {
                    Toast.makeText(context, R.string.sync_picker_drive_signin_failed_hint, 1).show();
                } else {
                    e4aVar.setValue(Boolean.TRUE);
                }
                break;
        }
        return woiVar;
    }
}
