package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.text.Spanned;
import android.view.inputmethod.EditorInfo;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public final class io4 {
    public static final Object i = new Object();
    public static volatile io4 j;
    public final ReentrantReadWriteLock a;
    public final xe0 b;
    public volatile byte c;
    public final do4 d;
    public final ho4 e;
    public final jy1 f;
    public final boolean g;
    public final xw3 h;

    public io4(qn5 qn5Var) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.a = reentrantReadWriteLock;
        this.c = (byte) 3;
        this.e = (ho4) qn5Var.b;
        boolean z = qn5Var.a;
        this.g = z;
        this.h = (xw3) qn5Var.c;
        this.b = new xe0(0);
        this.f = new jy1((byte) 8);
        do4 do4Var = new do4(this);
        this.d = do4Var;
        reentrantReadWriteLock.writeLock().lock();
        if (!z) {
            try {
                this.c = (byte) 0;
            } catch (Throwable th) {
                this.a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (c() == 0) {
            do4Var.a();
        }
    }

    public static io4 a() {
        io4 io4Var;
        synchronized (i) {
            io4Var = j;
            if (!(io4Var != null)) {
                throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
            }
        }
        return io4Var;
    }

    public static boolean d() {
        return j != null;
    }

    public final int b(CharSequence charSequence, int i2) {
        if (!(c() == 1)) {
            ds.r("Not initialized yet");
            return 0;
        }
        bn1.p("charSequence cannot be null", charSequence);
        do4 do4Var = this.d;
        if (do4Var.d) {
            return -1;
        }
        ai2 ai2Var = do4Var.a;
        ai2Var.getClass();
        if (i2 < 0 || i2 >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            pki[] pkiVarArr = (pki[]) spanned.getSpans(i2, i2 + 1, pki.class);
            if (pkiVarArr.length > 0) {
                return spanned.getSpanStart(pkiVarArr[0]);
            }
        }
        to4 to4Var = (to4) ai2Var.Z(charSequence, Math.max(0, i2 - 16), Math.min(charSequence.length(), i2 + 16), Integer.MAX_VALUE, true, 1, i2, null, null);
        if (to4Var != null) {
            return to4Var.a;
        }
        return -1;
    }

    public final int c() {
        this.a.readLock().lock();
        try {
            return this.c;
        } finally {
            this.a.readLock().unlock();
        }
    }

    public final void e() {
        if (!(this.g)) {
            ds.r("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
            return;
        }
        if (c() == 1) {
            return;
        }
        this.a.writeLock().lock();
        try {
            if (this.c == 0) {
                this.a.writeLock().unlock();
                return;
            }
            this.c = (byte) 0;
            this.a.writeLock().unlock();
            this.d.a();
        } catch (Throwable th) {
            this.a.writeLock().unlock();
            throw th;
        }
    }

    public final void f(Throwable th) {
        xe0 xe0Var = this.b;
        ArrayList arrayList = new ArrayList(xe0Var.u);
        this.a.writeLock().lock();
        try {
            this.c = (byte) 2;
            arrayList.addAll(xe0Var);
            xe0Var.clear();
            this.a.writeLock().unlock();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((go4) arrayList.get(i2)).a(th);
            }
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    public final void g() {
        xe0 xe0Var = this.b;
        ArrayList arrayList = new ArrayList(xe0Var.u);
        this.a.writeLock().lock();
        try {
            this.c = (byte) 1;
            arrayList.addAll(xe0Var);
            xe0Var.clear();
            this.a.writeLock().unlock();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((go4) arrayList.get(i2)).b();
            }
        } catch (Throwable th) {
            this.a.writeLock().unlock();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00a7  */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00cf, code lost:
    
        if (r10 != false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00d2, code lost:
    
        if (r10 != false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00d4, code lost:
    
        ((defpackage.i2g) r15).c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00da, code lost:
    
        return r15;
     */
    /* JADX WARN: Undo finally extract visitor
    java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "this.second" is null
    	at jadx.core.utils.Pair.hashCode(Pair.java:35)
    	at java.base/java.util.HashMap.hash(HashMap.java:338)
    	at java.base/java.util.HashMap.getNode(HashMap.java:576)
    	at java.base/java.util.HashMap.containsKey(HashMap.java:602)
    	at jadx.core.dex.visitors.finaly.traverser.state.TraverserGlobalCommonState.hasBlocksBeenCached(TraverserGlobalCommonState.java:35)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.MergePathActivePathTraverserHandler.handle(MergePathActivePathTraverserHandler.java:174)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.AbstractActivePathTraverserHandler.process(AbstractActivePathTraverserHandler.java:19)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.processHandlerImplementations(TraverserController.java:43)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.advance(TraverserController.java:156)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.process(TraverserController.java:79)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.findCommonInsns(MarkFinallyVisitor.java:404)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.extractFinally(MarkFinallyVisitor.java:284)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.processTryBlock(MarkFinallyVisitor.java:202)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.visit(MarkFinallyVisitor.java:135)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.CharSequence h(int r12, int r13, int r14, java.lang.CharSequence r15) {
        /*
            Method dump skipped, instruction units count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.io4.h(int, int, int, java.lang.CharSequence):java.lang.CharSequence");
    }

    public final void i(dtk dtkVar) {
        Handler handlerM = zsk.M();
        Objects.requireNonNull(handlerM);
        d23 d23Var = new d23(handlerM);
        bn1.p("initCallback cannot be null", dtkVar);
        go4 go4Var = new go4(d23Var, dtkVar);
        this.a.writeLock().lock();
        try {
            if (this.c == 1) {
                go4Var.b();
            } else if (this.c == 2) {
                go4Var.a(new IllegalStateException("Initialization failed prior to registering this callback, please add an initialization callback to the EmojiCompat.Config instead to see the cause."));
            } else {
                this.b.add(go4Var);
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }

    public final void j(EditorInfo editorInfo) {
        if (c() != 1 || editorInfo == null) {
            return;
        }
        Bundle bundle = editorInfo.extras;
        if (bundle == null) {
            bundle = new Bundle();
            editorInfo.extras = bundle;
        }
        do4 do4Var = this.d;
        if (do4Var.d) {
            return;
        }
        nl9 nl9Var = do4Var.b.a;
        int iA = nl9Var.a(4);
        bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iA != 0 ? ((ByteBuffer) nl9Var.v).getInt(iA + nl9Var.q) : 0);
        editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
    }
}
