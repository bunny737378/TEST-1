package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q9i implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ String u;
    public final /* synthetic */ int v;
    public final /* synthetic */ int w;
    public final /* synthetic */ Map x;
    public final /* synthetic */ String y;

    public /* synthetic */ q9i(String str, String str2, int i, int i2, Map map, String str3, byte b) {
        this.q = b;
        this.t = str;
        this.u = str2;
        this.v = i;
        this.w = i2;
        this.x = map;
        this.y = str3;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        String str = this.y;
        Map map = this.x;
        int i = this.w;
        int i2 = this.v;
        String str2 = this.u;
        String str3 = this.t;
        switch (b) {
            case 0:
                kad kadVar = (kad) obj;
                kadVar.getClass();
                kadVar.d(str3, "type", false);
                kadVar.d(str2, "period", false);
                kadVar.e(cg5.g(i2, kadVar, "page", false, i), "limit", false);
                kadVar.e("full,images", "extended", true);
                kad.f(kadVar, map);
                kadVar.c("Cache-Control", str);
                break;
            default:
                kad kadVar2 = (kad) obj;
                kadVar2.getClass();
                kadVar2.d(str3, "type", false);
                kadVar2.d(str2, "period", false);
                kadVar2.e(cg5.g(i2, kadVar2, "page", false, i), "limit", false);
                kadVar2.e("full,images", "extended", true);
                kad.f(kadVar2, map);
                kadVar2.c("Cache-Control", str);
                break;
        }
        return woiVar;
    }
}
