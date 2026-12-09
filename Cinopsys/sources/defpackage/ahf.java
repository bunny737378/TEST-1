package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ahf extends ojg implements vt5 {
    public final /* synthetic */ i9a A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ t8e y;
    public /* synthetic */ ip6 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ahf(i9a i9aVar, ja3 ja3Var, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.A = i9aVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        i9a i9aVar = this.A;
        t8e t8eVar = (t8e) obj;
        ip6 ip6Var = (ip6) obj2;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                ahf ahfVar = new ahf(i9aVar, ja3Var, (byte) 0);
                ahfVar.y = t8eVar;
                ahfVar.z = ip6Var;
                return ahfVar.x(woiVar);
            default:
                ahf ahfVar2 = new ahf(i9aVar, ja3Var, (byte) 1);
                ahfVar2.y = t8eVar;
                ahfVar2.z = ip6Var;
                return ahfVar2.x(woiVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0060  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        String str;
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        i9a i9aVar = this.A;
        switch (b) {
            case 0:
                t8e t8eVar = this.y;
                ip6 ip6Var = this.z;
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                nli nliVar = ip6Var.a;
                i9aVar.getClass();
                ihf.c(nliVar, "client_id", "27f7338b20ff8ac1b24fe8a737217d707f5365d4a731bde4bf457a9b68c1563c");
                ihf.c(nliVar, "app-name", "Cinopsys");
                ihf.c(nliVar, "app-version", "2.2.114");
                this.y = null;
                this.z = null;
                this.x = true;
                Object objA = t8eVar.q.a(ip6Var, this);
                return objA == jc3Var ? jc3Var : objA;
            default:
                t8e t8eVar2 = this.y;
                ip6 ip6Var2 = this.z;
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                nli nliVar2 = ip6Var2.a;
                ra6 ra6Var = ip6Var2.c;
                String strE = bf3.E(nliVar2);
                String strN = ra6Var.n("Authorization");
                i9aVar.getClass();
                strE.getClass();
                if (!edg.E0(strE, "/oauth2/", false)) {
                    str = h8e.M(strN != null ? xcg.f1(strN, "Bearer ") : null) ? "dbbcb942926a2d40e049a88100da1a7cd8cbc6a3615cd92f24476b52e32ff85b" : "27f7338b20ff8ac1b24fe8a737217d707f5365d4a731bde4bf457a9b68c1563c";
                }
                ihf.c(nliVar2, "client_id", str);
                ihf.c(nliVar2, "app-name", "cinopsys");
                ihf.c(nliVar2, "app-version", "2.2.114");
                ra6Var.w("simkl-api-key", str);
                this.y = null;
                this.z = null;
                this.x = true;
                Object objA2 = t8eVar2.q.a(ip6Var2, this);
                return objA2 == jc3Var ? jc3Var : objA2;
        }
    }
}
