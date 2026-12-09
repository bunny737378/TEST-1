package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class s98 {
    public static final ef8 g = new ef8("LocalBackup");
    public final wv0 a;
    public final Context b;
    public final g71 c;
    public final n61 d;
    public final n5g e;
    public final oyc f;

    public s98(wv0 wv0Var, Context context, g71 g71Var, n61 n61Var) {
        wv0Var.getClass();
        context.getClass();
        g71Var.getClass();
        n61Var.getClass();
        this.a = wv0Var;
        this.b = context;
        this.c = g71Var;
        this.d = n61Var;
        n5g n5gVarA = o5g.a(x98.a);
        this.e = n5gVarA;
        this.f = rn3.s(n5gVarA);
    }

    public final void a() {
        n5g n5gVar = this.e;
        aa8 aa8Var = (aa8) n5gVar.getValue();
        if ((aa8Var instanceof v98) || (aa8Var instanceof y98) || (aa8Var instanceof w98) || (aa8Var instanceof u98)) {
            n5gVar.n(null, x98.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(Uri uri, la3 la3Var) {
        p98 p98Var;
        if (la3Var instanceof p98) {
            p98Var = (p98) la3Var;
            int i = p98Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                p98Var.x = i - Integer.MIN_VALUE;
            } else {
                p98Var = new p98(this, la3Var);
            }
        } else {
            p98Var = new p98(this, la3Var);
        }
        Object obj = p98Var.v;
        int i2 = p98Var.x;
        ja3 ja3Var = null;
        byte b = 1;
        try {
            if (i2 == 0) {
                d26.N(obj);
                oca ocaVar = oca.t;
                ay3 ay3Var = xc4.a;
                gx3 gx3Var = gx3.u;
                ocaVar.getClass();
                yb3 yb3VarG = i53.G(ocaVar, gx3Var);
                o98 o98Var = new o98(this, uri, ja3Var, b);
                p98Var.x = 1;
                Object objT = i53.T(yb3VarG, o98Var, p98Var);
                jc3 jc3Var = jc3.q;
                if (objT == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
        } catch (Throwable unused) {
        }
        return woi.a;
    }

    public final boolean c() {
        n5g n5gVar = this.e;
        return (n5gVar.getValue() instanceof t98) || (n5gVar.getValue() instanceof z98);
    }

    /* JADX WARN: Not initialized variable reg: 11, insn: 0x00ff: MOVE (r7 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]) (LINE:256), block:B:40:0x00fc */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 9221. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object d(android.net.Uri r23, defpackage.la3 r24) {
        /*
            Method dump skipped, instruction units count: 922
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s98.d(android.net.Uri, la3):java.lang.Object");
    }

    public final ArrayList e(Uri uri) {
        ArrayList arrayList = new ArrayList();
        ContentResolver contentResolver = this.b.getContentResolver();
        Uri uriBuildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getTreeDocumentId(uri));
        uriBuildChildDocumentsUriUsingTree.getClass();
        Cursor cursorQuery = contentResolver.query(uriBuildChildDocumentsUriUsingTree, new String[]{"document_id", "_display_name", "last_modified", "_size"}, null, null, null);
        if (cursorQuery == null) {
            return arrayList;
        }
        try {
            int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("document_id");
            int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("_display_name");
            int columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow("last_modified");
            int columnIndexOrThrow4 = cursorQuery.getColumnIndexOrThrow("_size");
            while (cursorQuery.moveToNext()) {
                String string = cursorQuery.getString(columnIndexOrThrow2);
                if (string != null && n98.a(string)) {
                    Uri uriBuildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(uri, cursorQuery.getString(columnIndexOrThrow));
                    uriBuildDocumentUriUsingTree.getClass();
                    arrayList.add(new m98(uriBuildDocumentUriUsingTree, string, cursorQuery.getLong(columnIndexOrThrow3), cursorQuery.getLong(columnIndexOrThrow4)));
                }
            }
            cursorQuery.close();
            return arrayList;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                nal.g(cursorQuery, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(Uri uri, boolean z, la3 la3Var) {
        r98 r98Var;
        if (la3Var instanceof r98) {
            r98Var = (r98) la3Var;
            int i = r98Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                r98Var.x = i - Integer.MIN_VALUE;
            } else {
                r98Var = new r98(this, la3Var);
            }
        } else {
            r98Var = new r98(this, la3Var);
        }
        Object obj = r98Var.v;
        int i2 = r98Var.x;
        woi woiVar = woi.a;
        n5g n5gVar = this.e;
        ja3 ja3Var = null;
        try {
            if (i2 == 0) {
                d26.N(obj);
                if (c() || this.c.i.b()) {
                    return woiVar;
                }
                n5gVar.n(null, new z98());
                ay3 ay3Var = xc4.a;
                gx3 gx3Var = gx3.u;
                sj2 sj2Var = new sj2((Object) this, z, (Object) uri, ja3Var, (byte) 5);
                r98Var.x = 1;
                Object objT = i53.T(gx3Var, sj2Var, r98Var);
                jc3 jc3Var = jc3.q;
                if (objT == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
            n5gVar.n(null, y98.a);
            return woiVar;
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            leg.g0(g.a, "Local restore failed", th);
            String message = th.getMessage();
            if (message == null) {
                message = "Restore failed";
            }
            n5gVar.n(null, new w98(message, false, false));
            return woiVar;
        }
    }

    public final boolean g(Uri uri) {
        uri.getClass();
        return xg7.I0(this.b, uri);
    }
}
