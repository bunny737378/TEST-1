package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xmh implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ LinkedHashMap t;
    public final /* synthetic */ String u;

    public /* synthetic */ xmh(String str, LinkedHashMap linkedHashMap) {
        this.q = (byte) 2;
        this.u = str;
        this.t = linkedHashMap;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        LinkedHashMap linkedHashMap = this.t;
        String str = this.u;
        kad kadVar = (kad) obj;
        switch (b) {
            case 0:
                kadVar.getClass();
                kad.f(kadVar, linkedHashMap);
                kadVar.c("Cache-Control", str);
                break;
            case 1:
                kadVar.getClass();
                kad.f(kadVar, linkedHashMap);
                kadVar.c("Cache-Control", str);
                break;
            default:
                kadVar.getClass();
                kadVar.e(str, "filter_type", false);
                kad.f(kadVar, linkedHashMap);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ xmh(LinkedHashMap linkedHashMap, String str, byte b) {
        this.q = b;
        this.t = linkedHashMap;
        this.u = str;
    }
}
