package defpackage;

import android.content.ClipData;
import android.view.DragEvent;

/* JADX INFO: loaded from: classes2.dex */
public final class k1h implements of4 {
    public final /* synthetic */ c1h q;
    public final /* synthetic */ d1h t;
    public final /* synthetic */ c1h u;
    public final /* synthetic */ c1h v;
    public final /* synthetic */ c1h w;
    public final /* synthetic */ c1h x;

    public k1h(c1h c1hVar, d1h d1hVar, c1h c1hVar2, c1h c1hVar3, c1h c1hVar4, c1h c1hVar5) {
        this.q = c1hVar;
        this.t = d1hVar;
        this.u = c1hVar2;
        this.v = c1hVar3;
        this.w = c1hVar4;
        this.x = c1hVar5;
    }

    @Override // defpackage.of4
    public final void A0(hf4 hf4Var) {
        this.w.j(hf4Var);
    }

    @Override // defpackage.of4
    public final void D(hf4 hf4Var) {
        this.u.j(hf4Var);
    }

    @Override // defpackage.of4
    public final void L0(hf4 hf4Var) {
        DragEvent dragEvent = hf4Var.a;
        float x = dragEvent.getX();
        float y = dragEvent.getY();
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(x)) << 32) | (((long) Float.floatToRawIntBits(y)) & 4294967295L);
        h1h h1hVar = this.v.t;
        dh7 dh7VarC = h1hVar.J.c();
        if (dh7VarC != null && dh7VarC.w()) {
            jFloatToRawIntBits = dh7VarC.K(jFloatToRawIntBits);
        }
        int iE = h1hVar.J.e(jFloatToRawIntBits, true);
        if (iE >= 0) {
            h1hVar.I.m(ual.c(iE, iE));
        }
        h1hVar.K.C(y66.q, jFloatToRawIntBits);
    }

    @Override // defpackage.of4
    public final void P(hf4 hf4Var) {
        this.x.j(hf4Var);
    }

    @Override // defpackage.of4
    public final boolean c1(hf4 hf4Var) {
        String string;
        this.q.j(hf4Var);
        DragEvent dragEvent = hf4Var.a;
        ClipData clipData = dragEvent.getClipData();
        dragEvent.getClipDescription();
        h1h h1hVar = this.t.t;
        h1hVar.y1();
        h1hVar.K.b();
        int itemCount = clipData.getItemCount();
        boolean z = false;
        for (int i = 0; i < itemCount; i++) {
            z = z || clipData.getItemAt(i).getText() != null;
        }
        if (z) {
            StringBuilder sb = new StringBuilder();
            int itemCount2 = clipData.getItemCount();
            boolean z2 = false;
            for (int i2 = 0; i2 < itemCount2; i2++) {
                CharSequence text = clipData.getItemAt(i2).getText();
                if (text != null) {
                    if (z2) {
                        sb.append("\n");
                    }
                    sb.append(text);
                    z2 = true;
                }
            }
            string = sb.toString();
        } else {
            string = null;
        }
        lyb.u(h1hVar);
        if (string != null) {
            egi.k(h1hVar.I, string, false, false, 30);
        }
        return true;
    }

    @Override // defpackage.of4
    public final void J0(hf4 hf4Var) {
    }
}
