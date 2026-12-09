package defpackage;

import android.content.ClipData;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d1h implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ h1h t;

    public /* synthetic */ d1h(h1h h1hVar, byte b) {
        this.q = b;
        this.t = h1hVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        String string;
        switch (this.q) {
            case 0:
                h1h h1hVar = this.t;
                h1hVar.y1();
                h1hVar.K.b();
                ClipData clipData = ((di2) obj).a;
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
                return Boolean.TRUE;
            default:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                h1h h1hVar2 = this.t;
                i53.A(h1hVar2.h1(), null, lc3.v, new lb1(obj, (Object) h1hVar2, zBooleanValue, (ja3) null, (byte) 15), 1);
                return woi.a;
        }
    }
}
