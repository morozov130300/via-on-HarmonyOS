package kotlin.collections.builders;

import defpackage.hw2;
import defpackage.kz;
import defpackage.lz;
import defpackage.rv2;
import defpackage.xe0;
import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
/* JADX INFO: loaded from: classes.dex */
public final class SerializedCollection implements Externalizable {
    public static final a Companion = new a(null);
    private static final long serialVersionUID = 0;
    public static final int tagList = 0;
    public static final int tagSet = 1;
    private Collection<?> collection;
    private final int tag;

    public SerializedCollection(Collection<?> collection, int i) {
        collection.getClass();
        this.collection = collection;
        this.tag = i;
    }

    private final Object readResolve() {
        return this.collection;
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        Collection<?> collectionA;
        objectInput.getClass();
        byte b = objectInput.readByte();
        int i = b & 1;
        if ((b & (-2)) != 0) {
            rv2.a("Unsupported flags value: ", b);
            return;
        }
        int i2 = objectInput.readInt();
        if (i2 < 0) {
            rv2.a("Illegal size value: ", i2);
            return;
        }
        int i3 = 0;
        if (i == 0) {
            List listD = kz.d(i2);
            while (i3 < i2) {
                listD.add(objectInput.readObject());
                i3++;
            }
            collectionA = kz.a(listD);
        } else {
            if (i != 1) {
                rv2.a("Unsupported collection type tag: ", i);
                return;
            }
            Set setB = hw2.b(i2);
            while (i3 < i2) {
                setB.add(objectInput.readObject());
                i3++;
            }
            collectionA = hw2.a(setB);
        }
        this.collection = collectionA;
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.getClass();
        objectOutput.writeByte(this.tag);
        objectOutput.writeInt(this.collection.size());
        Iterator<?> it = this.collection.iterator();
        while (it.hasNext()) {
            objectOutput.writeObject(it.next());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-df8ea02fc164b2ed8fd824868c7701853eaa3ef32b905c3dda0fcb4c00d3d31c */
    public static final class a {
        public /* synthetic */ a(xe0 xe0Var) {
            this();
        }

        public a() {
        }
    }

    public SerializedCollection() {
        this(lz.h(), 0);
    }
}
