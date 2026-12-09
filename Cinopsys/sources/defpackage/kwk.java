package defpackage;

import android.os.Bundle;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class kwk implements nb0 {
    public final /* synthetic */ iik a;

    public kwk(iik iikVar) {
        this.a = iikVar;
    }

    @Override // defpackage.h6l
    public final void a(String str, String str2, Bundle bundle, long j) {
        iik iikVar = this.a;
        if (((HashSet) iikVar.q).contains(str2)) {
            Bundle bundle2 = new Bundle();
            rx6 rx6Var = huk.a;
            String strE0 = zsk.e0(str2, jn4.n, jn4.k);
            if (strE0 != null) {
                str2 = strE0;
            }
            bundle2.putString("events", str2);
            ((pe8) iikVar.t).B(2, bundle2);
        }
    }
}
