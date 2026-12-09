package defpackage;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: loaded from: classes.dex */
public final class j33 implements Map<String, q4d>, zc7 {
    private static final i33 Companion = new i33();
    public final Map q;
    public final cvg t;

    public j33(Map map) {
        map.getClass();
        this.q = map;
        this.t = new cvg(new bf0(this, (byte) 8));
    }

    public static final String b(j33 j33Var) throws NoSuchAlgorithmException {
        i33 i33Var = Companion;
        Map map = j33Var.q;
        i33Var.getClass();
        hb7 hb7Var = dc7.a;
        aw7 aw7Var = s4d.a;
        hb7Var.getClass();
        aw7Var.getClass();
        String string = i33.a(zsk.c0(hb7Var, map, aw7Var)).toString();
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = string.getBytes(g52.a);
        bytes.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes);
        bArrDigest.getClass();
        return ze0.V0(bArrDigest, "", new xd2((byte) 12), 30);
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ q4d compute(String str, BiFunction<? super String, ? super q4d, ? extends q4d> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ q4d computeIfAbsent(String str, Function<? super String, ? extends q4d> function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ q4d computeIfPresent(String str, BiFunction<? super String, ? super q4d, ? extends q4d> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return this.q.containsKey((String) obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (!(obj instanceof q4d)) {
            return false;
        }
        return this.q.containsValue((q4d) obj);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<String, q4d>> entrySet() {
        return this.q.entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j33) && e77.i(this.q, ((j33) obj).q);
    }

    @Override // java.util.Map
    public final q4d get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return (q4d) this.q.get((String) obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.q.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.q.isEmpty();
    }

    @Override // java.util.Map
    public final Set<String> keySet() {
        return this.q.keySet();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ q4d merge(String str, q4d q4dVar, BiFunction<? super q4d, ? super q4d, ? extends q4d> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ q4d put(String str, q4d q4dVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends String, ? extends q4d> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ q4d putIfAbsent(String str, q4d q4dVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final q4d remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ q4d replace(String str, q4d q4dVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction<? super String, ? super q4d, ? extends q4d> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.q.size();
    }

    public final String toString() {
        return "ConfigTopic(items=" + this.q + ')';
    }

    @Override // java.util.Map
    public final Collection<q4d> values() {
        return this.q.values();
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ boolean replace(String str, q4d q4dVar, q4d q4dVar2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
