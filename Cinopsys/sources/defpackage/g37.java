package defpackage;

import com.google.android.gms.common.api.Status;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class g37 extends h60 {
    public g37(int i) {
        super(new Status(i, String.format(Locale.getDefault(), "Install Error(%d): %s", Integer.valueOf(i), akk.a(i)), null, null));
        if (i != 0) {
            return;
        }
        ds.i("errorCode should not be 0.");
        throw null;
    }
}
