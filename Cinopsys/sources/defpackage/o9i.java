package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o9i implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ String u;
    public final /* synthetic */ int v;
    public final /* synthetic */ Map w;

    public /* synthetic */ o9i(String str, String str2, int i, Map map, byte b) {
        this.q = b;
        this.t = str;
        this.u = str2;
        this.v = i;
        this.w = map;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        Map map = this.w;
        int i = this.v;
        String str = this.u;
        String str2 = this.t;
        kad kadVar = (kad) obj;
        switch (b) {
            case 0:
                kadVar.getClass();
                kadVar.d(str2, "type", true);
                kadVar.d(str, "start_date", false);
                kadVar.d(Integer.valueOf(i), "days", false);
                kadVar.e("full,images", "extended", false);
                kad.f(kadVar, map);
                break;
            default:
                kadVar.getClass();
                kadVar.d(str2, "type", true);
                kadVar.d(str, "start_date", false);
                kadVar.d(Integer.valueOf(i), "days", false);
                kadVar.e("full,images", "extended", false);
                kad.f(kadVar, map);
                break;
        }
        return woiVar;
    }
}
