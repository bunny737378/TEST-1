package defpackage;

import android.view.View;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class za1 implements jd4 {
    public final /* synthetic */ List a;

    public za1(List list) {
        this.a = list;
    }

    @Override // defpackage.jd4
    public final void a() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setRenderEffect(null);
        }
    }
}
