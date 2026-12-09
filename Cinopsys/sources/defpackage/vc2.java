package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class vc2 implements xn3 {
    public static final qpb a = new qpb("theme_mode");
    public static final ArrayList b;
    public static final Map c;

    static {
        ws4 ws4Var = wv0.z;
        ArrayList arrayList = new ArrayList(rl2.t0(ws4Var, 10));
        g2 g2Var = new g2(ws4Var);
        while (g2Var.hasNext()) {
            wv0 wv0Var = (wv0) g2Var.next();
            qpb qpbVar = zsg.p;
            wv0Var.getClass();
            String lowerCase = wv0Var.name().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            arrayList.add(new qpb(lowerCase.concat("_instant_sync")));
        }
        b = arrayList;
        c = jk8.S(new k3b(new qpb("access_token"), new e00((byte) 2)), new k3b(new qpb("refresh_token"), new e00((byte) 3)), new k3b(new qpb("token_expires_at"), new e00((byte) 4)), new k3b(new qpb("user_slug"), new e00((byte) 5)), new k3b(new qpb("user_name"), new e00((byte) 6)), new k3b(new qpb("user_avatar"), new e00((byte) 7)), new k3b(new qpb("instant_sync"), new e00((byte) 8)), new k3b(new qpb("trakt_instant_upload"), new e00((byte) 9)));
    }

    @Override // defpackage.xn3
    public final Object b(Object obj, zn3 zn3Var) {
        t3a t3aVar = (t3a) obj;
        t3a t3aVarG = t3aVar.g();
        for (Map.Entry entry : c.entrySet()) {
            qpb qpbVar = (qpb) entry.getKey();
            ut5 ut5Var = (ut5) entry.getValue();
            Object objC = t3aVar.c(qpbVar);
            if (objC != null) {
                ut5Var.p(t3aVarG, objC);
                t3aVarG.d(qpbVar);
            }
        }
        qpb qpbVar2 = a;
        if (e77.i(t3aVarG.c(qpbVar2), "neon_noir")) {
            t3aVarG.f(qpbVar2, "dark");
        }
        ArrayList arrayList = b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            qpb qpbVar3 = (qpb) obj2;
            qpbVar3.getClass();
            if (!t3aVarG.a.containsKey(qpbVar3)) {
                t3aVarG.f(qpbVar3, Boolean.TRUE);
            }
        }
        return t3aVarG.h();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0039  */
    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    /* JADX WARN: Code duplicated, block: B:18:0x004b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:? A[LOOP:1: B:17:0x0049->B:28:?, LOOP_END, SYNTHETIC] */
    @Override // defpackage.xn3
    public final Object c(ja3 ja3Var, Object obj) {
        boolean z;
        ArrayList arrayList;
        int size;
        int i;
        Object obj2;
        t3a t3aVar = (t3a) obj;
        Map map = c;
        if (!map.isEmpty()) {
            Iterator it = map.entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    if (t3aVar.c((qpb) ((Map.Entry) it.next()).getKey()) != null) {
                    }
                } else if (e77.i(t3aVar.c(a), "neon_noir")) {
                    z = false;
                    arrayList = b;
                    if (arrayList != null || !arrayList.isEmpty()) {
                        size = arrayList.size();
                        i = 0;
                        while (i < size) {
                            obj2 = arrayList.get(i);
                            i++;
                            if (t3aVar.c((qpb) obj2) == null) {
                            }
                        }
                    }
                }
                z = true;
                break;
            }
        } else {
            if (e77.i(t3aVar.c(a), "neon_noir")) {
                z = true;
                break;
            }
            z = false;
            arrayList = b;
            if (arrayList != null) {
                size = arrayList.size();
                i = 0;
                while (i < size) {
                    obj2 = arrayList.get(i);
                    i++;
                    if (t3aVar.c((qpb) obj2) == null) {
                        z = true;
                        break;
                    }
                }
            } else {
                size = arrayList.size();
                i = 0;
                while (i < size) {
                    obj2 = arrayList.get(i);
                    i++;
                    if (t3aVar.c((qpb) obj2) == null) {
                        z = true;
                        break;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // defpackage.xn3
    public final void a() {
    }
}
