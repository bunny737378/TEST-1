package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jda implements sv5 {
    public static final jda a;
    private static final i9e descriptor;

    static {
        jda jdaVar = new jda();
        a = jdaVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.database.backup.NoteBackup", jdaVar, 10);
        zlbVar.l("backendNoteId", true);
        zlbVar.l("traktNoteId", true);
        zlbVar.l("mediaType", false);
        zlbVar.l("backendId", true);
        zlbVar.l("traktId", true);
        zlbVar.l("seasonNumber", true);
        zlbVar.l("episodeNumber", true);
        zlbVar.l("noteText", false);
        zlbVar.l("createdAt", true);
        zlbVar.l("updatedAt", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = lda.k;
        ocg ocgVar = ocg.a;
        y47 y47Var = y47.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(y47Var), zj7VarArr[2].getValue(), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(y47Var), rn3.C(y47Var), ocgVar, rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = lda.k;
        String str = null;
        boolean z = true;
        String str2 = null;
        int i = 0;
        String str3 = null;
        Integer num = null;
        wh9 wh9Var = null;
        String str4 = null;
        Integer num2 = null;
        Integer num3 = null;
        Integer num4 = null;
        String strO = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str3 = (String) h13VarC.y(i9eVar, 0, ocg.a, str3);
                    i |= 1;
                    break;
                case 1:
                    num = (Integer) h13VarC.y(i9eVar, 1, y47.a, num);
                    i |= 2;
                    break;
                case 2:
                    wh9Var = (wh9) h13VarC.s(i9eVar, 2, (id7) zj7VarArr[2].getValue(), wh9Var);
                    i |= 4;
                    break;
                case 3:
                    str4 = (String) h13VarC.y(i9eVar, 3, ocg.a, str4);
                    i |= 8;
                    break;
                case 4:
                    num2 = (Integer) h13VarC.y(i9eVar, 4, y47.a, num2);
                    i |= 16;
                    break;
                case 5:
                    num3 = (Integer) h13VarC.y(i9eVar, 5, y47.a, num3);
                    i |= 32;
                    break;
                case 6:
                    num4 = (Integer) h13VarC.y(i9eVar, 6, y47.a, num4);
                    i |= 64;
                    break;
                case 7:
                    strO = h13VarC.o(i9eVar, 7);
                    i |= 128;
                    break;
                case 8:
                    str2 = (String) h13VarC.y(i9eVar, 8, ocg.a, str2);
                    i |= 256;
                    break;
                case 9:
                    str = (String) h13VarC.y(i9eVar, 9, ocg.a, str);
                    i |= 512;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new lda(i, str3, num, wh9Var, str4, num2, num3, num4, strO, str2, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        lda ldaVar = (lda) obj;
        ldaVar.getClass();
        Integer num = ldaVar.b;
        String str = ldaVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = lda.k;
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 1, y47.a, num);
        }
        id7 id7Var = (id7) zj7VarArr[2].getValue();
        wh9 wh9Var = ldaVar.c;
        String str2 = ldaVar.j;
        String str3 = ldaVar.i;
        Integer num2 = ldaVar.g;
        Integer num3 = ldaVar.f;
        Integer num4 = ldaVar.e;
        String str4 = ldaVar.d;
        i13VarC.o(i9eVar, 2, id7Var, wh9Var);
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || num4 != null) {
            i13VarC.z(i9eVar, 4, y47.a, num4);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 5, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 6, y47.a, num2);
        }
        i13VarC.w(i9eVar, 7, ldaVar.h);
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 9, ocg.a, str2);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
