package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p9i implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ Map u;
    public final /* synthetic */ String v;

    public /* synthetic */ p9i(String str, int i, Map map) {
        this.q = (byte) 0;
        this.v = str;
        this.t = i;
        this.u = map;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        String str = this.v;
        Map map = this.u;
        int i = this.t;
        kad kadVar = (kad) obj;
        switch (b) {
            case 0:
                kadVar.d(ee6.h(kadVar, "start_date", str, false, i), "days", false);
                kadVar.e("full,images", "extended", false);
                kad.f(kadVar, map);
                break;
            case 1:
                kadVar.e(cg5.h(kadVar, i, "page", false, 30), "limit", false);
                kadVar.e("full,images", "extended", true);
                kad.f(kadVar, map);
                kadVar.c("Cache-Control", str);
                break;
            default:
                kadVar.e(cg5.h(kadVar, i, "page", false, 30), "limit", false);
                kadVar.e("full,images", "extended", true);
                kad.f(kadVar, map);
                kadVar.c("Cache-Control", str);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ p9i(int i, Map map, String str, byte b) {
        this.q = b;
        this.t = i;
        this.u = map;
        this.v = str;
    }
}
