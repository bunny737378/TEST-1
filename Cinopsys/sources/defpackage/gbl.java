package defpackage;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public abstract class gbl {
    public static final vgl a;

    static {
        Object imkVar;
        ((amk) wlk.a).getClass();
        AtomicReference atomicReference = emk.x;
        String strReplace = "Phlogger";
        if (atomicReference.get() != null) {
            gmk gmkVar = (gmk) atomicReference.get();
            imkVar = new imk(strReplace, gmkVar.a, gmkVar.b, gmkVar.c);
        } else {
            for (int i = 7; i >= 0; i--) {
                char cCharAt = "Phlogger".charAt(i);
                if (cCharAt == '$') {
                    strReplace = "Phlogger".replace('$', '.');
                    break;
                } else {
                    if (cCharAt == '.') {
                        break;
                    }
                }
            }
            emk emkVar = new emk(strReplace);
            if (emk.u || emk.v) {
                emkVar.t = new hmk(strReplace);
            } else if (emk.w) {
                gmk gmkVar2 = imk.z;
                emkVar.t = new imk(strReplace, Level.OFF, gmkVar2.b, gmkVar2.c);
            } else {
                emkVar.t = null;
            }
            ConcurrentLinkedQueue concurrentLinkedQueue = cmk.a;
            concurrentLinkedQueue.offer(emkVar);
            imkVar = emkVar;
            if (atomicReference.get() != null) {
                while (true) {
                    emk emkVar2 = (emk) concurrentLinkedQueue.poll();
                    if (emkVar2 == null) {
                        break;
                    }
                    gmk gmkVar3 = (gmk) atomicReference.get();
                    emkVar2.t = new imk((String) emkVar2.q, gmkVar3.a, gmkVar3.b, gmkVar3.c);
                }
                emk.a0();
                imkVar = emkVar;
            }
        }
        a = new vgl(imkVar, (byte) 0);
    }
}
