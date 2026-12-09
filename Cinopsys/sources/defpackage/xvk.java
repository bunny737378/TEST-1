package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xvk extends xuh {
    @Override // defpackage.xuh
    public final vvk O(jxk jxkVar) {
        vvk vvkVar;
        vvk vvkVar2 = vvk.d;
        synchronized (jxkVar) {
            vvkVar = jxkVar.t;
            if (vvkVar != vvkVar2) {
                jxkVar.t = vvkVar2;
            }
        }
        return vvkVar;
    }

    @Override // defpackage.xuh
    public final zvk Q(jxk jxkVar) {
        zvk zvkVar;
        zvk zvkVar2 = zvk.c;
        synchronized (jxkVar) {
            zvkVar = jxkVar.u;
            if (zvkVar != zvkVar2) {
                jxkVar.u = zvkVar2;
            }
        }
        return zvkVar;
    }

    @Override // defpackage.xuh
    public final void S(zvk zvkVar, zvk zvkVar2) {
        zvkVar.b = zvkVar2;
    }

    @Override // defpackage.xuh
    public final void T(zvk zvkVar, Thread thread) {
        zvkVar.a = thread;
    }

    @Override // defpackage.xuh
    public final boolean U(jxk jxkVar, vvk vvkVar, vvk vvkVar2) {
        synchronized (jxkVar) {
            if (jxkVar.t != vvkVar) {
                return false;
            }
            jxkVar.t = vvkVar2;
            return true;
        }
    }

    @Override // defpackage.xuh
    public final boolean V(awk awkVar, Object obj, Object obj2) {
        synchronized (awkVar) {
            if (awkVar.q != obj) {
                return false;
            }
            awkVar.q = obj2;
            return true;
        }
    }

    @Override // defpackage.xuh
    public final boolean W(awk awkVar, zvk zvkVar, zvk zvkVar2) {
        synchronized (awkVar) {
            if (awkVar.u != zvkVar) {
                return false;
            }
            awkVar.u = zvkVar2;
            return true;
        }
    }
}
