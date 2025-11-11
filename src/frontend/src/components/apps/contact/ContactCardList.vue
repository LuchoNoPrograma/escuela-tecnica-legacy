<script setup lang="ts">
import { ref, onMounted, computed, shallowRef } from 'vue';
import BaseBreadcrumb from '@/components/shared/BaseBreadcrumb.vue';
import UiParentCard from '@/components/shared/UsicCardBase.vue';
import { useContactStore } from '@/stores/apps/contact';
import _ from 'lodash';
import ContactCardItem from './ContactCardItem.vue';
import SelectedContact from './SelectedContact.vue';
import EditContact from './EditContact.vue';
import AddContact from './AddContact.vue';

// icons
import { SearchOutlined, PlusOutlined } from '@ant-design/icons-vue';

const page = ref({ title: 'Card' });
const breadcrumbs = shallowRef([
  {
    title: 'Contact',
    disabled: false,
    href: '#'
  },
  {
    title: 'Card',
    disabled: true,
    href: '#'
  }
]);

const store = useContactStore();

onMounted(() => {
  store.fetchContacts();
});

const allContacts = computed(() => {
  return store.contact;
});
const searchValue = ref('');
const { flow, orderBy, groupBy, flatMap, get, filter } = _;
/* eslint-disable @typescript-eslint/no-explicit-any */
const groupItems = flow([
  (arr: any) => orderBy(arr, 'name'),
  (arr: any) => groupBy(arr, (o: any) => get(o, 'name[0]', '').toUpperCase()),
  (groups: any) => flatMap(groups, (v: any, k: any) => [k, ...v]),
  (arr: any) => filter(arr, (o: any) => get(o, 'name', '').toLowerCase().includes(searchValue.value.toLowerCase()))
]);
const filteredContact = computed(() => {
  return groupItems(allContacts.value);
});
const drawer = ref(false);
const contactDrawer = ref(false);

const editContact = ref(false);
</script>

<template>
  <BaseBreadcrumb :title="page.title" :breadcrumbs="breadcrumbs"></BaseBreadcrumb>
  <v-row>
    <v-col cols="12">
      <UiParentCard title="Contact List">
        <div class="d-flex align-center gap-3">
          <v-text-field variant="outlined" v-model="searchValue" persistent-placeholder placeholder="Search Contact" hide-details>
            <template v-slot:prepend-inner>
              <SearchOutlined class="text-lightText" />
            </template>
          </v-text-field>
          <v-btn class="ml-auto" elevation="0" variant="flat" color="primary" size="large" @click.stop="contactDrawer = !contactDrawer">
            <PlusOutlined :style="{ fontSize: '14px' }" />
            Add</v-btn
          >
        </div>
        <div>
          <ContactCardItem :getContacts="filteredContact" @openDrawer="drawer = true" />
        </div>
      </UiParentCard>
    </v-col>
  </v-row>
  <v-navigation-drawer v-model="drawer" temporary location="right" width="300">
    <SelectedContact @editContact="editContact = true" v-if="!editContact" />
    <EditContact @closeDrawer="(drawer = false), (editContact = false)" v-else />
  </v-navigation-drawer>
  <v-navigation-drawer v-model="contactDrawer" temporary location="right" width="300">
    <AddContact @closeDrawer="contactDrawer = false" />
  </v-navigation-drawer>
</template>
