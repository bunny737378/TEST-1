package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xw4 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ int v;
    public final /* synthetic */ int w;

    public /* synthetic */ xw4(int i, int i2, String str, String str2) {
        this.q = (byte) 4;
        this.v = i;
        this.w = i2;
        this.t = str;
        this.u = str2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x006c  */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        String str;
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.w;
        int i2 = this.v;
        Object obj2 = this.u;
        Object obj3 = this.t;
        switch (b) {
            case 0:
                String str2 = (String) obj2;
                hx4 hx4Var = (hx4) obj;
                hx4Var.getClass();
                return (e77.i(hx4Var.a, (String) obj3) && hx4Var.c == i2) ? hx4.a(hx4Var, null, 0, null, hx4Var.h.i(Integer.valueOf(i), Boolean.TRUE), hx4Var.i.i(Integer.valueOf(i), str2), null, null, 32383) : hx4Var;
            case 1:
                kad kadVar = (kad) obj;
                kadVar.getClass();
                kadVar.d((String) obj3, "id", false);
                kadVar.d((String) obj2, "rating", false);
                kadVar.e(cg5.g(i2, kadVar, "page", false, i), "limit", false);
                kadVar.e("full,images", "extended", false);
                return woiVar;
            case 2:
                kad kadVar2 = (kad) obj;
                kadVar2.getClass();
                kadVar2.c("Cache-Control", "no-cache");
                kadVar2.d((String) obj3, "section", false);
                kadVar2.e((String) obj2, "type", false);
                kadVar2.e(cg5.g(i2, kadVar2, "page", false, i), "limit", false);
                kadVar2.e("full", "extended", false);
                return woiVar;
            case 3:
                kad kadVar3 = (kad) obj;
                kadVar3.getClass();
                kadVar3.c("Cache-Control", "no-cache");
                kadVar3.d((String) obj3, "id", false);
                kadVar3.d((String) obj2, "list_id", false);
                kadVar3.d("movie,show,season,episode,person", "type", false);
                kadVar3.e(cg5.g(i2, kadVar3, "page", false, i), "limit", false);
                kadVar3.e("full,images", "extended", false);
                return woiVar;
            case 4:
                String str3 = (String) obj3;
                String str4 = (String) obj2;
                kad kadVar4 = (kad) obj;
                kadVar4.e(cg5.h(kadVar4, i2, "page", false, i), "limit", false);
                switch (str3) {
                    case "movies":
                        str = "movie_level_1,movie_level_2";
                        break;
                    case "episodes":
                        str = "episode_level_1";
                        break;
                    case "shows":
                        str = "show_level_1,show_level_2";
                        break;
                    case "seasons":
                        str = "season_level_1";
                        break;
                    default:
                        str = "movie_level_1,movie_level_2,show_level_1,show_level_2,season_level_1,episode_level_1";
                        break;
                }
                kadVar4.e(str, "extended", false);
                if (str4 != null) {
                    kadVar4.e(str4, "rating_in", false);
                }
                return woiVar;
            default:
                ((p1a) obj3).g((yu1) obj2, i2, i, ((Integer) obj).intValue());
                return woiVar;
        }
    }

    public /* synthetic */ xw4(Object obj, Object obj2, int i, int i2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = i;
        this.w = i2;
    }

    public /* synthetic */ xw4(String str, int i, int i2, String str2) {
        this.q = (byte) 0;
        this.t = str;
        this.v = i;
        this.w = i2;
        this.u = str2;
    }
}
