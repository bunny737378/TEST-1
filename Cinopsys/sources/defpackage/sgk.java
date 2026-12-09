package defpackage;

import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sgk implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ tgk t;

    public /* synthetic */ sgk(tgk tgkVar, byte b) {
        this.q = b;
        this.t = tgkVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        byte b = this.q;
        tgk tgkVar = this.t;
        switch (b) {
            case 0:
                f9j f9jVar = tgkVar.a;
                or4 or4Var = f9jVar.v;
                if (or4Var != null) {
                    or4Var.j(f9jVar.u);
                    return;
                } else {
                    e77.X("youTubePlayerInitListener");
                    throw null;
                }
            case 1:
                f9j f9jVar2 = tgkVar.a;
                for (b4 b4Var : f9jVar2.getListeners()) {
                    qgk f9jVar3 = f9jVar2.getInstance();
                    b4Var.getClass();
                    f9jVar3.getClass();
                }
                return;
            case 2:
                f9j f9jVar4 = tgkVar.a;
                for (b4 b4Var2 : f9jVar4.getListeners()) {
                    qgk f9jVar5 = f9jVar4.getInstance();
                    b4Var2.getClass();
                    f9jVar5.getClass();
                }
                return;
            case 3:
                f9j f9jVar6 = tgkVar.a;
                for (b4 b4Var3 : f9jVar6.getListeners()) {
                    qgk f9jVar7 = f9jVar6.getInstance();
                    b4Var3.getClass();
                    f9jVar7.getClass();
                }
                return;
            case 4:
                f9j f9jVar8 = tgkVar.a;
                for (b4 b4Var4 : f9jVar8.getListeners()) {
                    qgk f9jVar9 = f9jVar8.getInstance();
                    b4Var4.getClass();
                    f9jVar9.getClass();
                }
                return;
            case 5:
                f9j f9jVar10 = tgkVar.a;
                Iterator<T> it = f9jVar10.getListeners().iterator();
                while (it.hasNext()) {
                    ((b4) it.next()).c(f9jVar10.getInstance());
                }
                return;
            default:
                f9j f9jVar11 = tgkVar.a;
                for (b4 b4Var5 : f9jVar11.getListeners()) {
                    qgk f9jVar12 = f9jVar11.getInstance();
                    b4Var5.getClass();
                    f9jVar12.getClass();
                }
                return;
        }
    }

    public /* synthetic */ sgk(tgk tgkVar, float f, byte b) {
        this.q = b;
        this.t = tgkVar;
    }

    public /* synthetic */ sgk(tgk tgkVar, Enum r2, byte b) {
        this.q = b;
        this.t = tgkVar;
    }
}
