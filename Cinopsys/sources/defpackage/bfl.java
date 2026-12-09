package defpackage;

import android.util.Log;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bfl implements Function {
    public static final /* synthetic */ bfl a = new bfl();

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        String str = null;
        try {
            String str2 = (String) efl.a.invoke(null, (String) obj, null);
            if (!"".equals(str2)) {
                str = str2;
            }
        } catch (Exception e) {
            Log.e("SystemProperties", "get error", e);
        }
        return str != null ? str : "";
    }
}
