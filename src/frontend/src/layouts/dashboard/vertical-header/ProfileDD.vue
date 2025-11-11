<script lang="ts" setup>
import {ref, inject, type Ref} from 'vue';
import axiosService from "@/service/axiosService";
import type { UsuarioDto, PersonaSimpleDto } from "@/model/entity";
// icons
import {
  CommentOutlined,
  EditOutlined,
  LockOutlined,
  LogoutOutlined,
  ProfileOutlined,
  QuestionCircleOutlined,
  SettingOutlined,
  UnorderedListOutlined,
  UserOutlined,
  WalletOutlined
} from '@ant-design/icons-vue';
import {useAutenticacionStore} from "@/stores/autenticacionStore";

const tab = ref(null);
const autenticacionStore = useAutenticacionStore();

//const userLog = ref<UsuarioDto>({} as UsuarioDto);
  const userLog = inject('userLog') as Ref<UsuarioDto>;

</script>

<template>
  <!-- ---------------------------------------------- -->
  <!-- profile DD -->
  <!-- ---------------------------------------------- -->
  <div>
    <div class="d-flex align-center pa-5">
      <v-avatar class="mr-2" size="32">
        <img alt="Julia" src="@/assets/images/users/avatar-1.png" width="32"/>
      </v-avatar>
      <div>
        <h6 class="text-h6 mb-0">{{ userLog?.nombreUsuario }}</h6>
        <p class="text-caption mb-0"> {{ userLog?.personaSimpleDto?.nombreCompleto || 'Nombre no disponible' }}</p>
      </div>
      <div class="ml-auto">
        <v-btn color="primary" icon rounded="sm" size="large" variant="text" @click="autenticacionStore.cerrarSesion()">
          <LogoutOutlined :style="{ fontSize: '20px' }"/>
        </v-btn>
      </div>
    </div>
    <v-tabs v-model="tab" color="primary" grow>
      <v-tab value="111">
        <UserOutlined class="v-icon--start"/>
        Perfil
      </v-tab>
      <!-- <v-tab value="222">
        <SettingOutlined class="v-icon--start"/>
        Setting
      </v-tab> -->
    </v-tabs>
    <perfect-scrollbar style="height: calc(100vh - 100px); max-height: 40px">
      <v-window v-model="tab">
        <v-window-item value="111">
          <v-list aria-busy="true" aria-label="profile list" class="py-0">
            <!-- <v-list-item color="primary" rounded="0" value="Edit profile">
              <template v-slot:prepend>
                <EditOutlined :style="{ fontSize: '14px' }" class="mr-4"/>
              </template>

              <v-list-item-title class="text-h6"> Editar Perfil</v-list-item-title>
            </v-list-item> -->

            <!-- <v-list-item color="primary" rounded="0" value="View Profile">
              <template v-slot:prepend>
                <UserOutlined :style="{ fontSize: '14px' }" class="mr-4"/>
              </template>

              <v-list-item-title class="text-h6"> View Profile</v-list-item-title>
            </v-list-item>

            <v-list-item color="primary" rounded="0" value="Social Profile">
              <template v-slot:prepend>
                <ProfileOutlined :style="{ fontSize: '14px' }" class="mr-4"/>
              </template>

              <v-list-item-title class="text-h6"> Social Profile</v-list-item-title>
            </v-list-item>

            <v-list-item color="primary" rounded="0" value="Billing">
              <template v-slot:prepend>
                <WalletOutlined :style="{ fontSize: '14px' }" class="mr-4"/>
              </template>

              <v-list-item-title class="text-h6"> Billing</v-list-item-title>
            </v-list-item> -->

            <v-list-item color="secondary" rounded="0" @click="autenticacionStore.cerrarSesion()">
              <template v-slot:prepend>
                <LogoutOutlined :style="{ fontSize: '14px' }" class="mr-4"/>
              </template>

              <v-list-item-title class="text-subtitle-2"> Salir</v-list-item-title>
            </v-list-item>
          </v-list>
        </v-window-item>
        <!-- <v-window-item value="222">
          <v-list aria-busy="true" aria-label="profile list" class="py-0">
            <v-list-item color="primary" rounded="0" value="Support">
              <template v-slot:prepend>
                <QuestionCircleOutlined :style="{ fontSize: '14px' }" class="mr-4"/>
              </template>

              <v-list-item-title class="text-h6"> Support</v-list-item-title>
            </v-list-item>

            <v-list-item color="primary" rounded="0" value="Account">
              <template v-slot:prepend>
                <UserOutlined :style="{ fontSize: '14px' }" class="mr-4"/>
              </template>

              <v-list-item-title class="text-h6"> Account settings</v-list-item-title>
            </v-list-item>

            <v-list-item color="primary" rounded="0" value="Privacy">
              <template v-slot:prepend>
                <LockOutlined :style="{ fontSize: '14px' }" class="mr-4"/>
              </template>

              <v-list-item-title class="text-h6"> Privacy center</v-list-item-title>
            </v-list-item>

            <v-list-item color="primary" rounded="0" value="Feedback">
              <template v-slot:prepend>
                <CommentOutlined :style="{ fontSize: '14px' }" class="mr-4"/>
              </template>

              <v-list-item-title class="text-h6"> Feedback</v-list-item-title>
            </v-list-item>

            <v-list-item color="primary" rounded="0" value="History">
              <template v-slot:prepend>
                <UnorderedListOutlined :style="{ fontSize: '14px' }" class="mr-4"/>
              </template>

              <v-list-item-title class="text-h6"> History</v-list-item-title>
            </v-list-item>
          </v-list>
        </v-window-item> -->
      </v-window>
    </perfect-scrollbar>
  </div>
</template>
