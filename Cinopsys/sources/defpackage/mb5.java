package defpackage;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class mb5 implements Closeable {
    public static final wc7 q;
    public static final p6b t;

    static {
        wc7 wc7Var;
        try {
            Class.forName("java.nio.file.Files");
            wc7Var = new sba();
        } catch (ClassNotFoundException unused) {
            wc7Var = new wc7();
        }
        q = wc7Var;
        String str = p6b.t;
        String property = System.getProperty("java.io.tmpdir");
        property.getClass();
        t = bg2.m(property);
        ClassLoader classLoader = dbd.class.getClassLoader();
        classLoader.getClass();
        new dbd(classLoader);
    }

    public ssf B(p6b p6bVar, boolean z) throws IOException {
        p6bVar.getClass();
        if (!z || !p(p6bVar)) {
            return new jva(new FileOutputStream(p6bVar.toFile(), false), new kbh());
        }
        throw new IOException(p6bVar + " already exists.");
    }

    public l1g E(p6b p6bVar) {
        p6bVar.getClass();
        return new q27(new FileInputStream(p6bVar.toFile()), kbh.d);
    }

    public void c(p6b p6bVar, p6b p6bVar2) throws IOException {
        p6bVar.getClass();
        p6bVar2.getClass();
        if (p6bVar.toFile().renameTo(p6bVar2.toFile())) {
            return;
        }
        throw new IOException("failed to move " + p6bVar + " to " + p6bVar2);
    }

    public final void g(p6b p6bVar) throws IOException {
        je0 je0Var = new je0();
        while (p6bVar != null && !p(p6bVar)) {
            je0Var.addFirst(p6bVar);
            p6bVar = p6bVar.c();
        }
        Iterator<E> it = je0Var.iterator();
        while (it.hasNext()) {
            i((p6b) it.next());
        }
    }

    public void i(p6b p6bVar) throws IOException {
        p6bVar.getClass();
        throw new IOException(this + " is read-only");
    }

    public void l(p6b p6bVar) {
        p6bVar.getClass();
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File file = p6bVar.toFile();
        if (file.delete() || !file.exists()) {
            return;
        }
        vbd.t("failed to delete ", p6bVar);
    }

    public final void m(p6b p6bVar) {
        p6bVar.getClass();
        l(p6bVar);
    }

    public final boolean p(p6b p6bVar) {
        p6bVar.getClass();
        return y(p6bVar) != null;
    }

    public List r(p6b p6bVar) {
        ArrayList arrayListG = wc7.G(p6bVar, true);
        arrayListG.getClass();
        ArrayList arrayList = new ArrayList();
        int size = arrayListG.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListG.get(i);
            i++;
            p6b p6bVar2 = (p6b) obj;
            p6bVar2.getClass();
            arrayList.add(p6bVar2);
        }
        ul2.v0(arrayList);
        return arrayList;
    }

    public List v(p6b p6bVar) {
        int i = 0;
        ArrayList arrayListG = wc7.G(p6bVar, false);
        if (arrayListG == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int size = arrayListG.size();
        while (i < size) {
            Object obj = arrayListG.get(i);
            i++;
            p6b p6bVar2 = (p6b) obj;
            p6bVar2.getClass();
            arrayList.add(p6bVar2);
        }
        ul2.v0(arrayList);
        return arrayList;
    }

    public final pn3 w(p6b p6bVar) throws FileNotFoundException {
        p6bVar.getClass();
        pn3 pn3VarY = y(p6bVar);
        if (pn3VarY != null) {
            return pn3VarY;
        }
        qp3.k("no such file: ", p6bVar);
        return null;
    }

    public pn3 y(p6b p6bVar) {
        p6bVar.getClass();
        File file = p6bVar.toFile();
        boolean zIsFile = file.isFile();
        boolean zIsDirectory = file.isDirectory();
        long jLastModified = file.lastModified();
        long length = file.length();
        if (!zIsFile && !zIsDirectory && jLastModified == 0 && length == 0 && !file.exists()) {
            return null;
        }
        return new pn3(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null);
    }

    public uc7 z(p6b p6bVar) {
        return new uc7(new RandomAccessFile(p6bVar.toFile(), "r"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
