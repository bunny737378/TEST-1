package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pa7 implements nka {
    public final /* synthetic */ byte a;

    public /* synthetic */ pa7(byte b) {
        this.a = b;
    }

    @Override // defpackage.zp4
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new cq4("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                oka okaVar = (oka) obj2;
                okaVar.a(bgc.f, entry.getKey());
                okaVar.a(bgc.g, entry.getValue());
                return;
            default:
                throw new cq4("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
