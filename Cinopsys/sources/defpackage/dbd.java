package defpackage;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.JarURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class dbd extends mb5 {
    public static final p6b x;
    public final ClassLoader u;
    public final mb5 v;
    public final cvg w;

    static {
        String str = p6b.t;
        x = bg2.m("/");
    }

    public dbd(ClassLoader classLoader) {
        wc7 wc7Var = mb5.q;
        wc7Var.getClass();
        this.u = classLoader;
        this.v = wc7Var;
        this.w = new cvg(new qs7(this, (byte) 17));
    }

    public static String G(p6b p6bVar) {
        p6b p6bVar2 = x;
        p6bVar2.getClass();
        p6bVar.getClass();
        return c.a(p6bVar2, p6bVar, true).d(p6bVar2).q.s();
    }

    @Override // defpackage.mb5
    public final ssf B(p6b p6bVar, boolean z) throws IOException {
        p6bVar.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // defpackage.mb5
    public final l1g E(p6b p6bVar) throws IOException {
        p6bVar.getClass();
        if (!jn4.Q(p6bVar)) {
            qp3.k("file not found: ", p6bVar);
            return null;
        }
        p6b p6bVar2 = x;
        p6bVar2.getClass();
        URL resource = this.u.getResource(c.a(p6bVar2, p6bVar, false).d(p6bVar2).q.s());
        if (resource == null) {
            qp3.k("file not found: ", p6bVar);
            return null;
        }
        URLConnection uRLConnectionOpenConnection = resource.openConnection();
        if (uRLConnectionOpenConnection instanceof JarURLConnection) {
            ((JarURLConnection) uRLConnectionOpenConnection).setUseCaches(false);
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        inputStream.getClass();
        return s06.r0(inputStream);
    }

    @Override // defpackage.mb5
    public final void c(p6b p6bVar, p6b p6bVar2) throws IOException {
        p6bVar.getClass();
        p6bVar2.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // defpackage.mb5
    public final void l(p6b p6bVar) throws IOException {
        p6bVar.getClass();
        throw new IOException(this + " is read-only");
    }

    @Override // defpackage.mb5
    public final List r(p6b p6bVar) throws FileNotFoundException {
        String strG = G(p6bVar);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z = false;
        for (k3b k3bVar : (List) this.w.getValue()) {
            mb5 mb5Var = (mb5) k3bVar.q;
            p6b p6bVar2 = (p6b) k3bVar.t;
            try {
                List listR = mb5Var.r(p6bVar2.e(strG));
                ArrayList arrayList = new ArrayList();
                for (Object obj : listR) {
                    if (jn4.Q((p6b) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    arrayList2.add(jn4.a0((p6b) obj2, p6bVar2));
                }
                vl2.x0(linkedHashSet, arrayList2);
                z = true;
            } catch (IOException unused) {
            }
        }
        if (z) {
            return ql2.y1(linkedHashSet);
        }
        qp3.k("file not found: ", p6bVar);
        return null;
    }

    @Override // defpackage.mb5
    public final List v(p6b p6bVar) {
        String strG = G(p6bVar);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = ((List) this.w.getValue()).iterator();
        boolean z = false;
        while (true) {
            ArrayList arrayList = null;
            if (!it.hasNext()) {
                break;
            }
            k3b k3bVar = (k3b) it.next();
            mb5 mb5Var = (mb5) k3bVar.q;
            p6b p6bVar2 = (p6b) k3bVar.t;
            List listV = mb5Var.v(p6bVar2.e(strG));
            if (listV != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listV) {
                    if (jn4.Q((p6b) obj)) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    arrayList3.add(jn4.a0((p6b) obj2, p6bVar2));
                }
                arrayList = arrayList3;
            }
            if (arrayList != null) {
                vl2.x0(linkedHashSet, arrayList);
                z = true;
            }
        }
        if (z) {
            return ql2.y1(linkedHashSet);
        }
        return null;
    }

    @Override // defpackage.mb5
    public final pn3 y(p6b p6bVar) {
        p6bVar.getClass();
        if (!jn4.Q(p6bVar)) {
            return null;
        }
        String strG = G(p6bVar);
        for (k3b k3bVar : (List) this.w.getValue()) {
            pn3 pn3VarY = ((mb5) k3bVar.q).y(((p6b) k3bVar.t).e(strG));
            if (pn3VarY != null) {
                return pn3VarY;
            }
        }
        return null;
    }

    @Override // defpackage.mb5
    public final uc7 z(p6b p6bVar) throws FileNotFoundException {
        if (!jn4.Q(p6bVar)) {
            qp3.k("file not found: ", p6bVar);
            return null;
        }
        String strG = G(p6bVar);
        Iterator it = ((List) this.w.getValue()).iterator();
        while (it.hasNext()) {
            k3b k3bVar = (k3b) it.next();
            try {
                return ((mb5) k3bVar.q).z(((p6b) k3bVar.t).e(strG));
            } catch (FileNotFoundException unused) {
            }
        }
        qp3.k("file not found: ", p6bVar);
        return null;
    }
}
