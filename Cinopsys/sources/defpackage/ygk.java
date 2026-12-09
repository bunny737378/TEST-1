package defpackage;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class ygk implements at5 {
    public final /* synthetic */ ahk a;

    public ygk(ahk ahkVar) {
        this.a = ahkVar;
    }

    @Override // defpackage.at5
    public final void a() {
        ArrayList arrayList = this.a.q;
        if (arrayList.isEmpty()) {
            ds.r("To enter fullscreen you need to first register a FullscreenListener.");
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((at5) obj).a();
        }
    }

    @Override // defpackage.at5
    public final void b(View view, qie qieVar) {
        ArrayList arrayList = this.a.q;
        if (arrayList.isEmpty()) {
            ds.r("To enter fullscreen you need to first register a FullscreenListener.");
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((at5) obj).b(view, qieVar);
        }
    }
}
